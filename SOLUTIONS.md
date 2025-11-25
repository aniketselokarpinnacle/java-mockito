# 📝 Unit Testing Solutions

> **⚠️ IMPORTANT:** Try to complete the tests yourself first before looking at these solutions!
> Learning happens when you struggle a bit and figure things out.

---

## 📚 EmailServiceTest Solutions

### Solution 1: testIsEmailValid_ValidEmail
```java
@Test
@DisplayName("Should validate correct email format")
void testIsEmailValid_ValidEmail() {
    // ARRANGE
    EmailService emailService = new EmailService();
    
    // ACT
    boolean result = emailService.isEmailValid("test@example.com");
    
    // ASSERT
    assertTrue(result);
}
```

### Solution 2: testIsEmailValid_InvalidEmail
```java
@Test
@DisplayName("Should reject invalid email format")
void testIsEmailValid_InvalidEmail() {
    // ARRANGE
    EmailService emailService = new EmailService();
    
    // ACT
    boolean result = emailService.isEmailValid("invalid-email");
    
    // ASSERT
    assertFalse(result);
}
```

### Solution 3: testIsEmailValid_NullEmail
```java
@Test
@DisplayName("Should reject null email")
void testIsEmailValid_NullEmail() {
    // ARRANGE
    EmailService emailService = new EmailService();
    
    // ACT
    boolean result = emailService.isEmailValid(null);
    
    // ASSERT
    assertFalse(result);
}
```

---

## 🎭 UserServiceTest Solutions

### Solution 1: testCreateUser_Success (Step 3)
```java
@Test
@DisplayName("Should create user successfully")
void testCreateUser_Success() {
    // ARRANGE
    String name = "John Doe";
    String email = "john@example.com";
    User savedUser = new User(1L, name, email);
    
    when(userRepository.save(any(User.class))).thenReturn(savedUser);
    
    // ACT
    User result = userService.createUser(name, email);
    
    // ASSERT
    assertNotNull(result);
    assertEquals(1L, result.getId());
    assertEquals(name, result.getName());
    assertEquals(email, result.getEmail());
    
    verify(userRepository, times(1)).save(any(User.class));
    verify(emailService, times(1)).sendWelcomeEmail(any(User.class));
}
```

### Solution 2: testCreateUser_EmptyName (Step 4)
```java
@Test
@DisplayName("Should throw exception when name is empty")
void testCreateUser_EmptyName() {
    // ACT & ASSERT
    IllegalArgumentException exception = assertThrows(
        IllegalArgumentException.class,
        () -> userService.createUser("", "john@example.com")
    );
    
    assertEquals("Name cannot be empty", exception.getMessage());
    
    // Verify no interactions
    verify(userRepository, never()).save(any(User.class));
    verify(emailService, never()).sendWelcomeEmail(any(User.class));
}
```

### Solution 3: testCreateUser_InvalidEmail (Step 4)
```java
@Test
@DisplayName("Should throw exception when email is invalid")
void testCreateUser_InvalidEmail() {
    // ACT & ASSERT
    IllegalArgumentException exception = assertThrows(
        IllegalArgumentException.class,
        () -> userService.createUser("John", "invalid-email")
    );
    
    assertEquals("Invalid email format", exception.getMessage());
    
    verifyNoInteractions(userRepository);
    verifyNoInteractions(emailService);
}
```

### Solution 4: testGetUserById_Found (Step 5)
```java
@Test
@DisplayName("Should return user when found")
void testGetUserById_Found() {
    // ARRANGE
    Long userId = 1L;
    User user = new User(userId, "John Doe", "john@example.com");
    when(userRepository.findById(userId)).thenReturn(java.util.Optional.of(user));
    
    // ACT
    java.util.Optional<User> result = userService.getUserById(userId);
    
    // ASSERT
    assertTrue(result.isPresent());
    assertEquals(userId, result.get().getId());
    assertEquals("John Doe", result.get().getName());
    
    verify(userRepository).findById(userId);
}
```

### Solution 5: testGetUserById_NotFound (Step 5)
```java
@Test
@DisplayName("Should return empty when user not found")
void testGetUserById_NotFound() {
    // ARRANGE
    Long userId = 999L;
    when(userRepository.findById(userId)).thenReturn(java.util.Optional.empty());
    
    // ACT
    java.util.Optional<User> result = userService.getUserById(userId);
    
    // ASSERT
    assertFalse(result.isPresent());
    
    verify(userRepository).findById(userId);
}
```

### Solution 6: testGetAllUsers (Step 6)
```java
@Test
@DisplayName("Should return all users")
void testGetAllUsers() {
    // ARRANGE
    List<User> users = java.util.Arrays.asList(
        new User(1L, "John", "john@example.com"),
        new User(2L, "Jane", "jane@example.com"),
        new User(3L, "Bob", "bob@example.com")
    );
    when(userRepository.findAll()).thenReturn(users);
    
    // ACT
    List<User> result = userService.getAllUsers();
    
    // ASSERT
    assertEquals(3, result.size());
    assertEquals("John", result.get(0).getName());
    assertEquals("Jane", result.get(1).getName());
    assertEquals("Bob", result.get(2).getName());
    
    verify(userRepository).findAll();
}
```

### Solution 7: testGetAllUsers_Empty (Step 6)
```java
@Test
@DisplayName("Should return empty list when no users")
void testGetAllUsers_Empty() {
    // ARRANGE
    List<User> emptyList = new java.util.ArrayList<>();
    when(userRepository.findAll()).thenReturn(emptyList);
    
    // ACT
    List<User> result = userService.getAllUsers();
    
    // ASSERT
    assertTrue(result.isEmpty());
    assertEquals(0, result.size());
    
    verify(userRepository).findAll();
}
```

### Solution 8: testDeleteUser_Success (Step 7)
```java
@Test
@DisplayName("Should delete user successfully")
void testDeleteUser_Success() {
    // ARRANGE
    Long userId = 1L;
    when(userRepository.existsById(userId)).thenReturn(true);
    doNothing().when(userRepository).deleteById(userId);
    
    // ACT
    boolean result = userService.deleteUser(userId);
    
    // ASSERT
    assertTrue(result);
    
    verify(userRepository).existsById(userId);
    verify(userRepository).deleteById(userId);
}
```

### Solution 9: testDeleteUser_NotFound (Step 7)
```java
@Test
@DisplayName("Should return false when user doesn't exist")
void testDeleteUser_NotFound() {
    // ARRANGE
    Long userId = 999L;
    when(userRepository.existsById(userId)).thenReturn(false);
    
    // ACT
    boolean result = userService.deleteUser(userId);
    
    // ASSERT
    assertFalse(result);
    
    verify(userRepository).existsById(userId);
    verify(userRepository, never()).deleteById(userId);
}
```

### Solution 10: testUpdateUser_Success (Step 8)
```java
@Test
@DisplayName("Should update user successfully")
void testUpdateUser_Success() {
    // ARRANGE
    Long userId = 1L;
    User existingUser = new User(userId, "Old Name", "old@example.com");
    when(userRepository.findById(userId)).thenReturn(java.util.Optional.of(existingUser));
    when(userRepository.save(any(User.class))).thenReturn(existingUser);
    
    // ACT
    User result = userService.updateUser(userId, "New Name", "new@example.com");
    
    // ASSERT
    assertEquals("New Name", result.getName());
    assertEquals("new@example.com", result.getEmail());
    
    verify(userRepository).findById(userId);
    verify(userRepository).save(existingUser);
}
```

### Solution 11: testUpdateUser_NotFound (Step 8)
```java
@Test
@DisplayName("Should throw exception when updating non-existent user")
void testUpdateUser_NotFound() {
    // ARRANGE
    Long userId = 999L;
    when(userRepository.findById(userId)).thenReturn(java.util.Optional.empty());
    
    // ACT & ASSERT
    assertThrows(
        IllegalArgumentException.class,
        () -> userService.updateUser(userId, "New Name", "new@example.com")
    );
    
    verify(userRepository).findById(userId);
    verify(userRepository, never()).save(any(User.class));
}
```

### Solution 12: testCreateUser_VerifyArgument (Step 9)
```java
@Test
@DisplayName("Should save user with correct details")
void testCreateUser_VerifyArgument() {
    // ARRANGE
    User savedUser = new User(1L, "Alice", "alice@example.com");
    when(userRepository.save(any(User.class))).thenReturn(savedUser);
    
    // ACT
    userService.createUser("Alice", "alice@example.com");
    
    // ASSERT
    verify(userRepository).save(userCaptor.capture());
    User capturedUser = userCaptor.getValue();
    
    assertEquals("Alice", capturedUser.getName());
    assertEquals("alice@example.com", capturedUser.getEmail());
}
```

### Solution 13: testVerificationModes (Step 10)
```java
@Test
@DisplayName("Demonstrate different verification modes")
void testVerificationModes() {
    // ARRANGE
    User user = new User(1L, "Bob", "bob@example.com");
    when(userRepository.save(any(User.class))).thenReturn(user);
    
    // ACT
    userService.createUser("Bob", "bob@example.com");
    
    // ASSERT
    verify(userRepository, times(1)).save(any(User.class));
    verify(userRepository, atLeastOnce()).save(any(User.class));
    verify(userRepository, atMost(1)).save(any(User.class));
    verify(emailService, never()).sendNotification(anyString(), anyString());
    
    verifyNoMoreInteractions(userRepository, emailService);
}
```

### Solution 14: testGetUserById_MultipleUsers (Step 11)
```java
@Test
@DisplayName("Should return different users for different IDs")
void testGetUserById_MultipleUsers() {
    // ARRANGE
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

### Solution 15: testConsecutiveCalls (Step 12)
```java
@Test
@DisplayName("Should return different values on consecutive calls")
void testConsecutiveCalls() {
    // ARRANGE
    when(userRepository.findById(1L))
        .thenReturn(java.util.Optional.of(new User(1L, "First", "first@example.com")))
        .thenReturn(java.util.Optional.of(new User(1L, "Second", "second@example.com")))
        .thenReturn(java.util.Optional.empty());
    
    // ACT & ASSERT
    assertEquals("First", userService.getUserById(1L).get().getName());
    assertEquals("Second", userService.getUserById(1L).get().getName());
    assertFalse(userService.getUserById(1L).isPresent());
}
```

### Solution 16: testDeleteUser_RepositoryThrowsException (Step 13)
```java
@Test
@DisplayName("Should handle repository exception")
void testDeleteUser_RepositoryThrowsException() {
    // ARRANGE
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

### Solution 17: testArgumentMatchers (Step 14)
```java
@Test
@DisplayName("Practice using different argument matchers")
void testArgumentMatchers() {
    // ARRANGE
    User user = new User(1L, "Test", "test@example.com");
    when(userRepository.save(any(User.class))).thenReturn(user);
    
    // ACT
    userService.createUser("Test", "test@example.com");
    
    // ASSERT
    verify(userRepository).save(any(User.class));
    verify(emailService).sendWelcomeEmail(any(User.class));
}
```

---

## 🎓 Practice Exercise Solutions

### Exercise 1: Very long name
```java
@Test
@DisplayName("Should handle very long name")
void testCreateUser_VeryLongName() {
    // ARRANGE
    String longName = "A".repeat(100);
    User savedUser = new User(1L, longName, "test@example.com");
    when(userRepository.save(any(User.class))).thenReturn(savedUser);
    
    // ACT
    User result = userService.createUser(longName, "test@example.com");
    
    // ASSERT
    assertNotNull(result);
    assertEquals(100, result.getName().length());
}
```

### Exercise 2: Email with multiple @ symbols
```java
@Test
@DisplayName("Should accept email with multiple @ symbols")
void testCreateUser_MultipleAtSymbols() {
    // ARRANGE
    String email = "test@@example.com";
    User savedUser = new User(1L, "Test", email);
    when(userRepository.save(any(User.class))).thenReturn(savedUser);
    
    // ACT
    User result = userService.createUser("Test", email);
    
    // ASSERT
    assertNotNull(result);
    assertEquals(email, result.getEmail());
}
```

### Exercise 3: 1000 users
```java
@Test
@DisplayName("Should handle large list of users")
void testGetAllUsers_LargeList() {
    // ARRANGE
    List<User> largeList = new java.util.ArrayList<>();
    for (int i = 0; i < 1000; i++) {
        largeList.add(new User((long) i, "User" + i, "user" + i + "@example.com"));
    }
    when(userRepository.findAll()).thenReturn(largeList);
    
    // ACT
    List<User> result = userService.getAllUsers();
    
    // ASSERT
    assertEquals(1000, result.size());
    verify(userRepository).findAll();
}
```

### Exercise 4: Update only name
```java
@Test
@DisplayName("Should update only name when email is null")
void testUpdateUser_OnlyName() {
    // ARRANGE
    Long userId = 1L;
    User existingUser = new User(userId, "Old Name", "same@example.com");
    when(userRepository.findById(userId)).thenReturn(java.util.Optional.of(existingUser));
    when(userRepository.save(any(User.class))).thenReturn(existingUser);
    
    // ACT
    User result = userService.updateUser(userId, "New Name", null);
    
    // ASSERT
    assertEquals("New Name", result.getName());
    assertEquals("same@example.com", result.getEmail());
}
```

### Exercise 5: Update only email
```java
@Test
@DisplayName("Should update only email when name is null")
void testUpdateUser_OnlyEmail() {
    // ARRANGE
    Long userId = 1L;
    User existingUser = new User(userId, "Same Name", "old@example.com");
    when(userRepository.findById(userId)).thenReturn(java.util.Optional.of(existingUser));
    when(userRepository.save(any(User.class))).thenReturn(existingUser);
    
    // ACT
    User result = userService.updateUser(userId, null, "new@example.com");
    
    // ASSERT
    assertEquals("Same Name", result.getName());
    assertEquals("new@example.com", result.getEmail());
}
```

### Exercise 6: Email service throws exception
```java
@Test
@DisplayName("Should handle email service exception")
void testCreateUser_EmailServiceThrowsException() {
    // ARRANGE
    User savedUser = new User(1L, "Test", "test@example.com");
    when(userRepository.save(any(User.class))).thenReturn(savedUser);
    doThrow(new RuntimeException("Email service down"))
        .when(emailService).sendWelcomeEmail(any(User.class));
    
    // ACT & ASSERT
    assertThrows(RuntimeException.class, () -> {
        userService.createUser("Test", "test@example.com");
    });
    
    verify(userRepository).save(any(User.class));
    verify(emailService).sendWelcomeEmail(any(User.class));
}
```

### Exercise 7: Verify no email on failure
```java
@Test
@DisplayName("Should not send email when user creation fails")
void testCreateUser_NoEmailOnFailure() {
    // ACT & ASSERT
    assertThrows(IllegalArgumentException.class, () -> {
        userService.createUser("", "test@example.com");
    });
    
    // Email should never be called
    verify(emailService, never()).sendWelcomeEmail(any(User.class));
    verify(emailService, never()).sendNotification(anyString(), anyString());
    verifyNoInteractions(emailService);
}
```

### Exercise 8: Multiple calls to getAllUsers
```java
@Test
@DisplayName("Should call findAll twice when getAllUsers is called twice")
void testGetAllUsers_CalledTwice() {
    // ARRANGE
    List<User> users = java.util.Arrays.asList(
        new User(1L, "John", "john@example.com")
    );
    when(userRepository.findAll()).thenReturn(users);
    
    // ACT
    userService.getAllUsers();
    userService.getAllUsers();
    
    // ASSERT
    verify(userRepository, times(2)).findAll();
}
```

---

## 💡 Key Takeaways

1. **Always follow AAA pattern** - Makes tests readable
2. **Mock external dependencies** - Test in isolation
3. **Verify interactions** - Ensure methods are called correctly
4. **Test edge cases** - Null, empty, exceptions
5. **Keep tests independent** - Each test stands alone

---

## 🎯 What's Next?

Now that you have the solutions:

1. **Compare** your code with these solutions
2. **Understand** any differences
3. **Refactor** your tests to improve them
4. **Add more tests** - Think of new scenarios
5. **Practice TDD** - Write tests before code

Remember: The goal is not to memorize, but to understand the patterns! 🚀
