package com.example.service;

import com.example.model.User;
import com.example.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

/**
 * Step 3-14: Complete Unit Testing Guide
 * 
 * Follow the UNIT-TESTING-GUIDE.md to complete these tests!
 * 
 * Key Concepts:
 * - @Mock: Creates fake dependencies
 * - @InjectMocks: Creates the object under test with fake dependencies
 * - when().thenReturn(): Defines what mocks return
 * - verify(): Checks that methods were called
 */
@ExtendWith(MockitoExtension.class) // Enables Mockito
class UserServiceTest {

    @Mock // Creates a fake UserRepository
    private UserRepository userRepository;

    @Mock // Creates a fake EmailService
    private EmailService emailService;

    @InjectMocks // Creates UserService with the mocks above
    private UserService userService;

    @Captor // Used to capture arguments passed to mocks
    private ArgumentCaptor<User> userCaptor;

    // ============================================
    // STEP 3: Your First Test with Mocks
    // ============================================

    @Test
    @DisplayName("Should create user successfully")
    void testCreateUser_Success() {
        // TODO: Follow Step 3 in the guide

        // ARRANGE
        // 1. Create test data
        String name = "John Doe";
        String email = "john.doe@example.com";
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

    // ============================================
    // STEP 4: Testing Edge Cases & Exceptions
    // ============================================

    @Test
    @DisplayName("Should throw exception when name is empty")
    void testCreateUser_EmptyName() {

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> userService.createUser("", "john@example.com"));

        assertEquals("Name cannot be empty", exception.getMessage());

        // Verify no interactions
        verify(userRepository, never()).save(any(User.class));
        verify(emailService, never()).sendWelcomeEmail(any(User.class));

    }

    @Test
    @DisplayName("Should throw exception when email is invalid")
    void testCreateUser_InvalidEmail() {
        // TODO: Test with email "invalid-email" (no @ symbol)

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> userService.createUser("John Doe", "invalid-email"));
        assertEquals("Invalid email format", exception.getMessage());
        verify(userRepository, never()).save(any(User.class));
        verify(emailService, never()).sendWelcomeEmail(any(User.class));

    }

    // ============================================
    // STEP 5: Testing Methods that Return Optional
    // ============================================

    @Test
    @DisplayName("Should return user when found")
    void testGetUserById_Found() {
        // TODO: Follow Step 5 in the guide

        // ARRANGE
        Long userId = 1L;
        User user = new User(userId, "Jane Doe", "jane.doe@example.com");
        when(userRepository.findById(userId)).thenReturn(Optional.of(user));
        // ACT
        Optional<User> result = userService.getUserById(userId);

        // ASSERT
        assertTrue(result.isPresent());
        String name = result.get().getName();
        Long id = result.get().getId();
        assertEquals(userId, id);
        assertEquals("Jane Doe", name);

    }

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

    // ============================================
    // STEP 6: Testing Collections
    // ============================================

    @Test
    @DisplayName("Should return all users")
    void testGetAllUsers() {
        // ARRANGE
        List<User> users = java.util.Arrays.asList(
                new User(1L, "John", "john@example.com"),
                new User(2L, "Jane", "jane@example.com"),
                new User(3L, "Bob", "bob@example.com"));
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

    // ============================================
    // STEP 7: Testing Boolean Returns & Void Methods
    // ============================================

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

    // ============================================
    // STEP 8: Testing Update Operations
    // ============================================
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

    @Test
    @DisplayName("Should throw exception when updating non-existent user")
    void testUpdateUser_NotFound() {
        // ARRANGE
        Long userId = 999L;
        when(userRepository.findById(userId)).thenReturn(java.util.Optional.empty());

        // ACT & ASSERT
        assertThrows(
                IllegalArgumentException.class,
                () -> userService.updateUser(userId, "New Name", "new@example.com"));

        verify(userRepository).findById(userId);
        verify(userRepository, never()).save(any(User.class));
    }
    // ============================================
    // STEP 9: ArgumentCaptor
    // ============================================

    @Test
    @DisplayName("Should save user with correct details")
    void testCreateUser_VerifyArgument() {
        // TODO: Follow Step 9 in the guide
        // Use ArgumentCaptor to capture what was passed to save()

    }

    // ============================================
    // STEP 10: Advanced Verification
    // ============================================

    @Test
    @DisplayName("Demonstrate different verification modes")
    void testVerificationModes() {
        // TODO: Follow Step 10 in the guide
        // Practice using times(), atLeastOnce(), atMost(), never()

    }

    // ============================================
    // STEP 11: Multiple Mock Behaviors
    // ============================================

    @Test
    @DisplayName("Should return different users for different IDs")
    void testGetUserById_MultipleUsers() {
        // TODO: Follow Step 11 in the guide
        // Setup different behaviors for different inputs

    }

    // ============================================
    // STEP 12: Consecutive Calls
    // ============================================

    @Test
    @DisplayName("Should return different values on consecutive calls")
    void testConsecutiveCalls() {
        // TODO: Follow Step 12 in the guide
        // Chain different return values

    }

    // ============================================
    // STEP 13: Testing Exceptions in Mocks
    // ============================================

    @Test
    @DisplayName("Should handle repository exception")
    void testDeleteUser_RepositoryThrowsException() {
        // TODO: Follow Step 13 in the guide
        // Make the mock throw an exception using doThrow()

    }

    // ============================================
    // STEP 14: Practice with Matchers
    // ============================================

    @Test
    @DisplayName("Practice using different argument matchers")
    void testArgumentMatchers() {
        // TODO: Follow Step 14 in the guide
        // Practice using any(), anyString(), eq(), etc.

    }
}
