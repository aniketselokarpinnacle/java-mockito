# 🚀 Unit Testing Cheat Sheet

Quick reference for JUnit 5 and Mockito. Keep this handy while writing tests!

---

## 📦 Basic Test Structure

```java
@ExtendWith(MockitoExtension.class)
class MyServiceTest {
    
    @Mock
    private Dependency dependency;
    
    @InjectMocks
    private MyService myService;
    
    @Test
    @DisplayName("Description of what this test does")
    void testMethodName() {
        // ARRANGE - Setup
        
        // ACT - Execute
        
        // ASSERT - Verify
    }
}
```

---

## ✅ JUnit Assertions

```java
// Equality
assertEquals(expected, actual)
assertEquals(expected, actual, "Error message")
assertNotEquals(expected, actual)

// Boolean
assertTrue(condition)
assertFalse(condition)

// Null checks
assertNull(object)
assertNotNull(object)

// Exceptions
assertThrows(ExceptionClass.class, () -> method())
assertDoesNotThrow(() -> method())

// Collections
assertIterableEquals(expectedList, actualList)

// Multiple assertions
assertAll(
    () -> assertEquals(expected1, actual1),
    () -> assertEquals(expected2, actual2)
)
```

---

## 🎭 Mockito Annotations

```java
@ExtendWith(MockitoExtension.class)  // Enable Mockito for JUnit 5
@Mock                                 // Create mock object
@InjectMocks                          // Create object with mocks injected
@Captor                               // Capture arguments
ArgumentCaptor<Type> captor;
```

---

## 🔧 Stubbing (Define Mock Behavior)

### Return Values
```java
when(mock.method()).thenReturn(value);
when(mock.method()).thenReturn(value1, value2, value3);  // Consecutive calls
when(mock.method(anyString())).thenReturn(value);
```

### Throw Exceptions
```java
when(mock.method()).thenThrow(new Exception());
when(mock.method()).thenThrow(Exception.class);
```

### Void Methods
```java
doNothing().when(mock).voidMethod();
doThrow(new Exception()).when(mock).voidMethod();
```

### Custom Logic
```java
when(mock.method(anyString())).thenAnswer(invocation -> {
    String arg = invocation.getArgument(0);
    return "processed: " + arg;
});
```

### Consecutive Calls
```java
when(mock.method())
    .thenReturn(value1)
    .thenReturn(value2)
    .thenReturn(value3);
```

---

## ✓ Verification (Check Method Calls)

### Basic Verification
```java
verify(mock).method();                      // Called exactly once
verify(mock, times(2)).method();            // Called exactly 2 times
verify(mock, never()).method();             // Never called
verify(mock, atLeastOnce()).method();       // At least once
verify(mock, atLeast(2)).method();          // At least 2 times
verify(mock, atMost(3)).method();           // At most 3 times
```

### No Interactions
```java
verifyNoInteractions(mock);                 // No methods called at all
verifyNoMoreInteractions(mock);             // Only verified methods called
```

### Verification with Arguments
```java
verify(mock).method(eq("exact value"));
verify(mock).method(any(User.class));
verify(mock).method(anyString());
```

---

## 🎯 Argument Matchers

```java
// Any
any()                           // Any object
any(User.class)                 // Any User object
anyString()                     // Any string
anyInt()                        // Any integer
anyLong()                       // Any long
anyBoolean()                    // Any boolean
anyList()                       // Any list
anyMap()                        // Any map
anyCollection()                 // Any collection

// Exact values
eq(value)                       // Exact value match
eq("string")                    // Exact string match

// Null checks
isNull()                        // Null value
isNotNull()                     // Non-null value

// String matchers
contains("substring")           // Contains substring
startsWith("prefix")            // Starts with prefix
endsWith("suffix")              // Ends with suffix
matches("regex")                // Matches regex pattern
```

### ⚠️ Important: When using matchers, use them for ALL arguments!
```java
// ✅ CORRECT
verify(mock).method(any(User.class), eq("test"));

// ❌ WRONG - mixing matcher and actual value
verify(mock).method(any(User.class), "test");
```

---

## 📦 ArgumentCaptor

```java
// Declare captor
@Captor
ArgumentCaptor<User> userCaptor;

// Or create in test
ArgumentCaptor<User> captor = ArgumentCaptor.forClass(User.class);

// Capture argument
verify(mock).method(captor.capture());

// Get captured value
User captured = captor.getValue();

// Get all captured values (if called multiple times)
List<User> allCaptured = captor.getAllValues();

// Verify captured value
assertEquals("expected", captured.getName());
```

---

## 🔄 Mock vs Spy

### Mock - All methods return defaults
```java
@Mock
UserService mock;  // All methods return null/false/0 unless stubbed

when(mock.method()).thenReturn(value);  // Must stub to get behavior
```

### Spy - Real methods called unless stubbed
```java
@Spy
UserService spy;  // Real methods are called

// Real method is called
spy.method();

// Stub specific method
when(spy.method()).thenReturn(value);
// or
doReturn(value).when(spy).method();  // Preferred for spies
```

---

## 🎯 Common Patterns

### Test Service Method
```java
@Test
void testCreateUser() {
    // ARRANGE
    User user = new User("John", "john@example.com");
    when(repository.save(any(User.class))).thenReturn(user);
    
    // ACT
    User result = service.createUser("John", "john@example.com");
    
    // ASSERT
    assertNotNull(result);
    assertEquals("John", result.getName());
    verify(repository).save(any(User.class));
}
```

### Test Exception
```java
@Test
void testInvalidInput() {
    // ACT & ASSERT
    IllegalArgumentException exception = assertThrows(
        IllegalArgumentException.class,
        () -> service.createUser("", "invalid")
    );
    
    assertEquals("Expected error message", exception.getMessage());
    verify(repository, never()).save(any());
}
```

### Test Optional Return
```java
@Test
void testFindById_Found() {
    // ARRANGE
    User user = new User(1L, "John", "john@example.com");
    when(repository.findById(1L)).thenReturn(Optional.of(user));
    
    // ACT
    Optional<User> result = service.getUserById(1L);
    
    // ASSERT
    assertTrue(result.isPresent());
    assertEquals("John", result.get().getName());
}

@Test
void testFindById_NotFound() {
    // ARRANGE
    when(repository.findById(999L)).thenReturn(Optional.empty());
    
    // ACT
    Optional<User> result = service.getUserById(999L);
    
    // ASSERT
    assertFalse(result.isPresent());
}
```

### Test Collection Return
```java
@Test
void testGetAll() {
    // ARRANGE
    List<User> users = Arrays.asList(
        new User(1L, "John", "john@example.com"),
        new User(2L, "Jane", "jane@example.com")
    );
    when(repository.findAll()).thenReturn(users);
    
    // ACT
    List<User> result = service.getAllUsers();
    
    // ASSERT
    assertEquals(2, result.size());
    assertEquals("John", result.get(0).getName());
}
```

### Test Void Method
```java
@Test
void testDelete() {
    // ARRANGE
    when(repository.existsById(1L)).thenReturn(true);
    doNothing().when(repository).deleteById(1L);
    
    // ACT
    boolean result = service.deleteUser(1L);
    
    // ASSERT
    assertTrue(result);
    verify(repository).existsById(1L);
    verify(repository).deleteById(1L);
}
```

### Use ArgumentCaptor
```java
@Test
void testArgumentCapture() {
    // ARRANGE
    @Captor
    ArgumentCaptor<User> captor;
    when(repository.save(any(User.class))).thenReturn(new User());
    
    // ACT
    service.createUser("John", "john@example.com");
    
    // ASSERT
    verify(repository).save(captor.capture());
    User captured = captor.getValue();
    assertEquals("John", captured.getName());
    assertEquals("john@example.com", captured.getEmail());
}
```

---

## ⚠️ Common Mistakes

### 1. Forgetting @ExtendWith
```java
// ❌ WRONG - Mocks will be null!
class MyTest {
    @Mock
    private Repository repo;  // This will be null
}

// ✅ CORRECT
@ExtendWith(MockitoExtension.class)
class MyTest {
    @Mock
    private Repository repo;
}
```

### 2. Mixing Matchers and Values
```java
// ❌ WRONG
verify(mock).method(any(User.class), "actualString");

// ✅ CORRECT
verify(mock).method(any(User.class), eq("actualString"));
```

### 3. Stubbing Void Methods Wrong
```java
// ❌ WRONG - void methods don't return!
when(mock.voidMethod()).thenReturn(...);

// ✅ CORRECT
doNothing().when(mock).voidMethod();
doThrow(exception).when(mock).voidMethod();
```

### 4. Not Verifying Interactions
```java
// ❌ INCOMPLETE - Only checking return value
User result = service.createUser("John", "john@example.com");
assertEquals("John", result.getName());

// ✅ COMPLETE - Also verify mock was called
verify(repository).save(any(User.class));
verify(emailService).sendWelcomeEmail(any(User.class));
```

---

## 💡 Best Practices

1. **One test, one concept** - Test one thing per test
2. **Descriptive names** - `testMethodName_Scenario_ExpectedResult`
3. **Use @DisplayName** - Make test purpose clear
4. **Follow AAA** - Arrange, Act, Assert
5. **Verify interactions** - Not just return values
6. **Test edge cases** - Null, empty, invalid inputs
7. **Keep tests independent** - No shared state
8. **Mock external dependencies only** - Don't mock value objects

---

## 🔍 Quick Debug Tips

```java
// Print what was called on a mock
System.out.println(mockingDetails(mock).printInvocations());

// Check if object is a mock
System.out.println(mockingDetails(object).isMock());

// Reset mock (not recommended, better to use @BeforeEach)
reset(mock);
```

---

## 📚 Keyboard Shortcuts (VS Code)

- `Ctrl+Shift+P` → "Run Test" - Run test at cursor
- `F5` - Debug test at cursor
- `Ctrl+Shift+T` - Run all tests
- `Ctrl+;` - Open Testing sidebar

---

## 🎯 Test Naming Conventions

```java
// Pattern 1: testMethodName_Scenario_ExpectedResult
testCreateUser_ValidInput_ReturnsUser()
testCreateUser_EmptyName_ThrowsException()

// Pattern 2: methodName_should_expectedBehavior_when_scenario
createUser_should_ReturnUser_when_InputIsValid()
createUser_should_ThrowException_when_NameIsEmpty()

// Pattern 3: given_when_then
given_ValidInput_when_CreateUser_then_ReturnUser()
given_EmptyName_when_CreateUser_then_ThrowException()
```

---

**💡 Pro Tip:** Keep this file open in a split view while writing tests!

**🔗 For detailed explanations:** See `UNIT-TESTING-GUIDE.md`
