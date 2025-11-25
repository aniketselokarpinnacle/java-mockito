# 📚 Unit Testing with Mockito - Step-by-Step Learning Guide

Welcome! This guide will teach you unit testing from scratch using JUnit 5 and Mockito. Follow each step, write the tests yourself, and learn by doing!

---

## 🎯 What You'll Learn

1. **Basic Unit Testing Concepts**
2. **JUnit 5 Fundamentals**
3. **Mockito - Mocking Dependencies**
4. **Argument Matchers & Captors**
5. **Verification & Advanced Techniques**
6. **Best Practices**

---

## 📋 Prerequisites

- Java installed (JDK 11+)
- Maven installed
- Basic Java knowledge
- This project structure already set up

---

## 🚀 Step 1: Understanding Unit Testing

### What is Unit Testing?
- Testing individual components (methods, classes) in isolation
- Fast, reliable, and repeatable
- Helps catch bugs early
- Serves as documentation

### The AAA Pattern
Every test follows this structure:
```java
@Test
void testMethodName() {
    // 1. ARRANGE - Set up test data and mocks
    // 2. ACT - Call the method you're testing
    // 3. ASSERT - Verify the results
}
```

### Why Mocking?
- Your code depends on other classes (repositories, services)
- You want to test YOUR code, not the dependencies
- Mocks simulate the behavior of dependencies

---

## 📝 Step 2: Your First Test - Testing Without Mocks

### Task 1: Test the EmailService (No Mocks Needed)

**File to create:** `src/test/java/com/example/service/EmailServiceTest.java`

```java
package com.example.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

class EmailServiceTest {

    @Test
    @DisplayName("Should validate correct email format")
    void testIsEmailValid_ValidEmail() {
        // TODO: Write your first test!
        // 1. ARRANGE: Create an EmailService object
        // 2. ACT: Call isEmailValid() with "test@example.com"
        // 3. ASSERT: Use assertTrue() to verify it returns true
    }

    @Test
    @DisplayName("Should reject invalid email format")
    void testIsEmailValid_InvalidEmail() {
        // TODO: Test with "invalid-email" - should return false
        // Use assertFalse()
    }

    @Test
    @DisplayName("Should reject null email")
    void testIsEmailValid_NullEmail() {
        // TODO: Test with null - should return false
    }
}
```

**✍️ Your Turn:** Write these three tests yourself!

**Hints:**
- Create object: `EmailService emailService = new EmailService();`
- Call method: `boolean result = emailService.isEmailValid("test@example.com");`
- Assert: `assertTrue(result);` or `assertFalse(result);`

**Run your tests:** `mvn test`

---

## 🎭 Step 3: Introduction to Mocking

Now let's test `UserService`. It depends on `UserRepository` and `EmailService`. We'll MOCK these dependencies!

### Task 2: Create Your First Test with Mocks

**File to create:** `src/test/java/com/example/service/UserServiceTest.java`

```java
package com.example.service;

import com.example.model.User;
import com.example.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)  // ← Enables Mockito
class UserServiceTest {

    @Mock  // ← Creates a fake UserRepository
    private UserRepository userRepository;

    @Mock  // ← Creates a fake EmailService
    private EmailService emailService;

    @InjectMocks  // ← Creates UserService and injects the mocks above
    private UserService userService;

    @Test
    @DisplayName("Should create user successfully")
    void testCreateUser_Success() {
        // TODO: Write this test following the steps below
        
        // ARRANGE
        // 1. Create test data
        String name = "John Doe";
        String email = "john@example.com";
        User savedUser = new User(1L, name, email);
        
        // 2. Tell the mock what to return when save() is called
        when(userRepository.save(any(User.class))).thenReturn(savedUser);
        
        // ACT
        // 3. Call the method under test
        User result = userService.createUser(name, email);
        
        // ASSERT
        // 4. Verify the result
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals(name, result.getName());
        assertEquals(email, result.getEmail());
        
        // 5. Verify that mocked methods were called
        verify(userRepository, times(1)).save(any(User.class));
        verify(emailService, times(1)).sendWelcomeEmail(any(User.class));
    }
}
```

**✍️ Your Turn:** Type this test and understand each part!

**Key Concepts:**
- `@Mock` - Creates a fake object
- `@InjectMocks` - Creates the real object with fake dependencies
- `when(...).thenReturn(...)` - Define mock behavior
- `verify(...)` - Check if a method was called
- `any(User.class)` - Matches any User argument

**Run it:** `mvn test`

---

## 🧪 Step 4: Testing Edge Cases & Exceptions

### Task 3: Test Invalid Inputs

Add these tests to your `UserServiceTest.java`:

```java
@Test
@DisplayName("Should throw exception when name is empty")
void testCreateUser_EmptyName() {
    // TODO: Write this test
    // Use assertThrows() to verify an exception is thrown
    
    // HINT:
    // IllegalArgumentException exception = assertThrows(
    //     IllegalArgumentException.class,
    //     () -> userService.createUser("", "john@example.com")
    // );
    // assertEquals("Name cannot be empty", exception.getMessage());
    
    // Also verify that repository.save() was NEVER called
    // verify(userRepository, never()).save(any(User.class));
}

@Test
@DisplayName("Should throw exception when email is invalid")
void testCreateUser_InvalidEmail() {
    // TODO: Test with email "invalid-email" (no @ symbol)
    // Should throw IllegalArgumentException with message "Invalid email format"
}
```

**✍️ Your Turn:** Write these tests!

---

## 🔍 Step 5: Testing Methods that Return Optional

### Task 4: Test getUserById()

```java
@Test
@DisplayName("Should return user when found")
void testGetUserById_Found() {
    // TODO: Complete this test
    
    // ARRANGE
    Long userId = 1L;
    User user = new User(userId, "John Doe", "john@example.com");
    // Make findById() return Optional.of(user)
    when(userRepository.findById(userId)).thenReturn(java.util.Optional.of(user));
    
    // ACT
    java.util.Optional<User> result = userService.getUserById(userId);
    
    // ASSERT
    // Check that result is present
    // Check that the user ID and name match
}

@Test
@DisplayName("Should return empty when user not found")
void testGetUserById_NotFound() {
    // TODO: Complete this test
    // Make findById() return Optional.empty()
    // Verify the result is empty using assertFalse(result.isPresent())
}
```

**✍️ Your Turn:** Complete these tests!

---

## 📊 Step 6: Testing Collections

### Task 5: Test getAllUsers()

```java
@Test
@DisplayName("Should return all users")
void testGetAllUsers() {
    // TODO: Complete this test
    
    // ARRANGE
    // Create a list of 2-3 users using Arrays.asList()
    // Make userRepository.findAll() return this list
    
    // ACT
    // Call userService.getAllUsers()
    
    // ASSERT
    // Check the list size
    // Check the first user's name
}

@Test
@DisplayName("Should return empty list when no users")
void testGetAllUsers_Empty() {
    // TODO: Test when repository returns empty list
    // Create empty list: List<User> emptyList = new ArrayList<>();
}
```

---

## 🗑️ Step 7: Testing Boolean Returns & Void Methods

### Task 6: Test deleteUser()

```java
@Test
@DisplayName("Should delete user successfully")
void testDeleteUser_Success() {
    // TODO: Complete this test
    
    // ARRANGE
    Long userId = 1L;
    when(userRepository.existsById(userId)).thenReturn(true);
    doNothing().when(userRepository).deleteById(userId);
    
    // ACT
    boolean result = userService.deleteUser(userId);
    
    // ASSERT
    // Verify result is true
    // Verify existsById() was called
    // Verify deleteById() was called
}

@Test
@DisplayName("Should return false when user doesn't exist")
void testDeleteUser_NotFound() {
    // TODO: Test when existsById() returns false
    // Verify deleteById() was NEVER called
}
```

---

## ✏️ Step 8: Testing Update Operations

### Task 7: Test updateUser()

```java
@Test
@DisplayName("Should update user successfully")
void testUpdateUser_Success() {
    // TODO: Write this test
    
    // ARRANGE
    // Create an existing user
    // Make findById() return Optional.of(existingUser)
    // Make save() return the updated user
    
    // ACT
    // Call updateUser() with new name and email
    
    // ASSERT
    // Verify the returned user has updated fields
    // Verify findById() and save() were called
}

@Test
@DisplayName("Should throw exception when updating non-existent user")
void testUpdateUser_NotFound() {
    // TODO: Test when findById() returns empty
    // Should throw IllegalArgumentException
}
```

---

## 🎯 Step 9: ArgumentCaptor - Inspecting Arguments

ArgumentCaptor lets you capture and inspect arguments passed to mocked methods.

### Task 8: Verify What Was Saved

```java
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;

// Add this at the top of your test class
@Captor
private ArgumentCaptor<User> userCaptor;

@Test
@DisplayName("Should save user with correct details")
void testCreateUser_VerifyArgument() {
    // ARRANGE
    User savedUser = new User(1L, "Alice", "alice@example.com");
    when(userRepository.save(any(User.class))).thenReturn(savedUser);
    
    // ACT
    userService.createUser("Alice", "alice@example.com");
    
    // ASSERT - Capture what was passed to save()
    verify(userRepository).save(userCaptor.capture());
    User capturedUser = userCaptor.getValue();
    
    // Now inspect the captured argument
    assertEquals("Alice", capturedUser.getName());
    assertEquals("alice@example.com", capturedUser.getEmail());
}
```

**✍️ Your Turn:** Add this test and understand how ArgumentCaptor works!

---

## 🔧 Step 10: Advanced Verification

### Task 9: Learn Different Verification Modes

```java
@Test
@DisplayName("Demonstrate different verification modes")
void testVerificationModes() {
    // ARRANGE
    User user = new User(1L, "Bob", "bob@example.com");
    when(userRepository.save(any(User.class))).thenReturn(user);
    
    // ACT
    userService.createUser("Bob", "bob@example.com");
    
    // ASSERT - Different ways to verify
    verify(userRepository, times(1)).save(any(User.class));        // Exactly once
    verify(userRepository, atLeastOnce()).save(any(User.class));   // At least once
    verify(userRepository, atMost(1)).save(any(User.class));       // At most once
    verify(emailService, never()).sendNotification(anyString(), anyString()); // Never called
    
    // Verify no other interactions
    verifyNoMoreInteractions(userRepository, emailService);
}
```

---

## 🎨 Step 11: Multiple Mock Behaviors

### Task 10: Different Returns for Different Inputs

```java
@Test
@DisplayName("Should return different users for different IDs")
void testGetUserById_MultipleUsers() {
    // ARRANGE - Setup different behaviors
    when(userRepository.findById(1L))
        .thenReturn(java.util.Optional.of(new User(1L, "User1", "user1@example.com")));
    when(userRepository.findById(2L))
        .thenReturn(java.util.Optional.of(new User(2L, "User2", "user2@example.com")));
    when(userRepository.findById(3L))
        .thenReturn(java.util.Optional.empty());
    
    // ACT & ASSERT
    assertTrue(userService.getUserById(1L).isPresent());
    assertEquals("User1", userService.getUserById(1L).get().getName());
    
    assertTrue(userService.getUserById(2L).isPresent());
    assertEquals("User2", userService.getUserById(2L).get().getName());
    
    assertFalse(userService.getUserById(3L).isPresent());
}
```

---

## 🔄 Step 12: Consecutive Calls

### Task 11: Different Returns on Multiple Calls

```java
@Test
@DisplayName("Should return different values on consecutive calls")
void testConsecutiveCalls() {
    // ARRANGE - Chain different return values
    when(userRepository.findById(1L))
        .thenReturn(java.util.Optional.of(new User(1L, "First", "first@example.com")))
        .thenReturn(java.util.Optional.of(new User(1L, "Second", "second@example.com")))
        .thenReturn(java.util.Optional.empty());
    
    // ACT & ASSERT - Each call returns next value
    assertEquals("First", userService.getUserById(1L).get().getName());
    assertEquals("Second", userService.getUserById(1L).get().getName());
    assertFalse(userService.getUserById(1L).isPresent());
}
```

---

## 💥 Step 13: Testing Exceptions in Mocks

### Task 12: Simulate Failures

```java
@Test
@DisplayName("Should handle repository exception")
void testDeleteUser_RepositoryThrowsException() {
    // ARRANGE - Make the mock throw an exception
    Long userId = 1L;
    when(userRepository.existsById(userId)).thenReturn(true);
    doThrow(new RuntimeException("Database error"))
        .when(userRepository).deleteById(userId);
    
    // ACT & ASSERT
    assertThrows(RuntimeException.class, () -> userService.deleteUser(userId));
    
    verify(userRepository).existsById(userId);
    verify(userRepository).deleteById(userId);
}
```

---

## 📚 Step 14: Understanding Argument Matchers

Common matchers you'll use:

```java
// In your tests, you can use:
any(User.class)      // Matches any User object
anyString()          // Matches any String
anyLong()            // Matches any Long
anyInt()             // Matches any Integer
eq(1L)               // Matches exact value 1L
isNull()             // Matches null
isNotNull()          // Matches non-null

// Example:
verify(emailService).sendWelcomeEmail(any(User.class));
verify(userRepository).findById(eq(1L));
```

### Task 13: Practice with Matchers

```java
@Test
@DisplayName("Practice using different argument matchers")
void testArgumentMatchers() {
    // ARRANGE
    User user = new User(1L, "Test", "test@example.com");
    when(userRepository.save(any(User.class))).thenReturn(user);
    
    // ACT
    userService.createUser("Test", "test@example.com");
    
    // ASSERT - Mix specific and generic matchers
    verify(userRepository).save(any(User.class));
    verify(emailService).sendWelcomeEmail(any(User.class));
    
    // Note: When you use matchers, use them for ALL arguments
    // DON'T MIX: verify(repo).method(eq("test"), any()) is OK
    // DON'T DO: verify(repo).method("test", any()) is WRONG
}
```

---

## ✅ Best Practices Checklist

### ✨ Writing Good Tests

1. **One Assertion Per Test** (mostly)
   - Each test should verify one specific behavior
   - Name tests clearly: `testMethodName_Scenario_ExpectedResult`

2. **Use Descriptive Names**
   ```java
   @DisplayName("Should throw exception when email is invalid")
   void testCreateUser_InvalidEmail_ThrowsException() { }
   ```

3. **Follow AAA Pattern**
   - Always structure: Arrange → Act → Assert

4. **Test Edge Cases**
   - Null values
   - Empty strings
   - Empty collections
   - Boundary values

5. **Verify Mock Interactions**
   - Use `verify()` to ensure methods were called
   - Use `never()` to ensure methods weren't called

6. **Keep Tests Independent**
   - Each test should run in isolation
   - Don't rely on test execution order

7. **Don't Mock Everything**
   - Mock external dependencies (DB, APIs)
   - Don't mock simple objects (User, DTOs)

---

## 🎓 Practice Exercises

Now that you've learned the basics, practice by writing these tests:

### Exercise Set 1: Basic Tests
1. Write a test for creating a user with a very long name (100+ characters)
2. Test createUser() with an email that has multiple @ symbols
3. Test getAllUsers() when repository returns a list of 1000 users

### Exercise Set 2: Advanced Tests
4. Test updateUser() when you update only the name (email stays same)
5. Test updateUser() when you update only the email (name stays same)
6. Create a test where emailService.sendWelcomeEmail() throws an exception

### Exercise Set 3: Verification
7. Create a test that verifies emailService methods are never called when user creation fails
8. Test that calls getAllUsers() twice and verifies findAll() was called twice

---

## 🐛 Common Mistakes to Avoid

1. **Not initializing mocks**
   ```java
   // ❌ WRONG - Missing @ExtendWith(MockitoExtension.class)
   @Mock
   private UserRepository userRepository; // This will be null!
   ```

2. **Mixing matchers and actual values**
   ```java
   // ❌ WRONG
   verify(repo).save(any(User.class), "actualString");
   
   // ✅ CORRECT
   verify(repo).save(any(User.class), eq("actualString"));
   ```

3. **Not stubbing void methods properly**
   ```java
   // ❌ WRONG
   when(emailService.sendWelcomeEmail(any())).thenReturn(...); // void method!
   
   // ✅ CORRECT
   doNothing().when(emailService).sendWelcomeEmail(any());
   ```

4. **Forgetting to verify**
   ```java
   // ❌ INCOMPLETE - Only checking return value
   User result = userService.createUser("John", "john@example.com");
   assertEquals("John", result.getName());
   
   // ✅ COMPLETE - Also verify interactions
   verify(userRepository).save(any(User.class));
   verify(emailService).sendWelcomeEmail(any(User.class));
   ```

---

## 📖 Quick Reference

### JUnit Assertions
```java
assertEquals(expected, actual)
assertNotEquals(expected, actual)
assertTrue(condition)
assertFalse(condition)
assertNull(object)
assertNotNull(object)
assertThrows(ExceptionClass.class, () -> method())
assertDoesNotThrow(() -> method())
```

### Mockito Stubbing
```java
when(mock.method()).thenReturn(value)
when(mock.method()).thenThrow(new Exception())
doNothing().when(mock).voidMethod()
doThrow(new Exception()).when(mock).voidMethod()
doReturn(value).when(mock).method()
```

### Mockito Verification
```java
verify(mock).method()
verify(mock, times(n)).method()
verify(mock, never()).method()
verify(mock, atLeastOnce()).method()
verify(mock, atLeast(n)).method()
verify(mock, atMost(n)).method()
verifyNoInteractions(mock)
verifyNoMoreInteractions(mock)
```

---

## 🎯 Next Steps

After completing this guide:

1. **Write all the TODO tests** - Don't skip any!
2. **Complete the practice exercises**
3. **Run `mvn test` frequently** - See your progress
4. **Experiment** - Try breaking tests to understand error messages
5. **Read test output** - Learn to interpret test results

---

## 🏆 Success Criteria

You've mastered unit testing when you can:

- [ ] Write a basic test without looking at examples
- [ ] Mock dependencies correctly
- [ ] Use `when().thenReturn()` and `verify()`
- [ ] Test both success and failure scenarios
- [ ] Understand error messages when tests fail
- [ ] Write tests before looking at implementation (TDD)

---

## 📚 Additional Resources

- **JUnit 5 Docs**: https://junit.org/junit5/docs/current/user-guide/
- **Mockito Docs**: https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html
- **Best Practices**: Google "Mockito best practices"

---

## 💡 Pro Tips

1. **Write tests first** - Try Test-Driven Development (TDD)
2. **Test coverage** - Run `mvn test jacoco:report` to see coverage
3. **Refactor tests** - Extract common setup to `@BeforeEach` methods
4. **Read others' tests** - Learn from open-source projects
5. **Ask questions** - Testing is a skill that takes practice!

---

Happy Testing! 🚀

Remember: **The best way to learn is by doing. Start writing tests now!**
