package com.example.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
class EmailServiceTest {


    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
    

    private final PrintStream originalOut = System.out;

  
    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }
    @Test
    @DisplayName("Should validate correct email format")
    void testIsEmailValid_ValidEmail() {
        // ARRANGE 
        EmailService emailService = new EmailService();
        
        // ACT
        boolean isValid = emailService.isEmailValid("Aniket.selokar@gmail.com");
        
        // ASSERT 
        assertTrue(isValid, "Valid email format should return true");
    }
    
    @Test
    @DisplayName("Should reject invalid email format")
    void testIsEmailValid_InvalidEmail() {
        // ARRANGE 
        EmailService emailService = new EmailService();
        
        // ACT
        boolean invalidOne = emailService.isEmailValid("Aniiket");          // No @ symbol
        boolean invalidTwo = emailService.isEmailValid("AMiket.selokar");    // No @ symbol
        boolean invalidFour = emailService.isEmailValid("Aniket@selokar");   // Missing dot in domain
        
        // ASSERT 
        assertFalse(invalidOne, "Email without @ should be invalid");
        assertFalse(invalidTwo, "Email without @ should be invalid");
        assertFalse(invalidFour, "Email without dot in domain should be invalid");
    }
    @DisplayName("Should reject null email")
    void testIsEmailValid_NullEmail() {
        // ARRANGE
        EmailService emailService = new EmailService();
        
        // ACT
        boolean isValid = emailService.isEmailValid(null);
        
        // ASSERT
        assertFalse(isValid, "Null email should be invalid");
    }
    @Test
    @DisplayName("Should reject email without dot")
    void testIsEmailValid_NoDot() {
        // ARRANGE 
        EmailService emailService = new EmailService();
        
        // ACT
        boolean invalidThree = emailService.isEmailValid("Aniket.selokar@gmailcom");
        
        // ASSERT
        assertFalse(invalidThree, "Email without dot in domain should be invalid");
    }

    @Test
    @DisplayName("Should throw exception for invalid email in sendNotification")
    void testSendNotification_InvalidEmail_Exception() {
        // ARRANGE 
        EmailService emailService = new EmailService();

        // ACT & ASSERT
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            emailService.sendNotification("invalid-email", "Test Message");
        }, "Should throw IllegalArgumentException for invalid email");
        
        // ASSERT 
        String expectedMessage = "Invalid email address";
        String actualMessage = exception.getMessage();
        assertTrue(actualMessage.contains(expectedMessage), 
            "Exception message should contain: " + expectedMessage);
    }
   
    @Test
    @DisplayName("Should send notification for valid email")
    void testSendNotification_ValidEmail() {
        // ARRANGE 
        EmailService emailService = new EmailService();
        String validEmail = "valid.email@example.com";
        String message = "Test Message";
        
        // ACT
        assertDoesNotThrow(() -> {
            emailService.sendNotification(validEmail, message);
        }, "Should not throw exception for valid email");
        
        // ASSERT
        String expectedOutput = "Sending notification to: " + validEmail + " with message: " + message;
        String actualOutput = outputStreamCaptor.toString().trim();
        assertTrue(actualOutput.contains(expectedOutput), 
            "Console output should contain: '" + expectedOutput + "'");
        
        assertTrue(emailService.isEmailValid(validEmail), 
            "Email should be validated as valid");
    }
    @Test
    @DisplayName("Should validate correct email format - additional test")
    void testIsEmailValid_ValidEmail_Additional() {
        // ARRANGE
        EmailService emailService = new EmailService();
        String validEmail = "valid.email@example.com";
        String message = "Test Message";
        // ACT
        assertDoesNotThrow(()->{
            emailService.sendNotification(validEmail,message);
        }, "Should not throw exception for valid email");
        String expcetedConsoleMessage  = "Sending notification to: " + validEmail + " with message: " + message ;
        ByteArrayOutputStream actualOutput = outputStreamCaptor;
        String acuString = actualOutput.toString();
        String fianlString = acuString.trim();
        // ASSERT
        assertTrue(fianlString.contains(expcetedConsoleMessage),    
            "Console output should contain: '" + expcetedConsoleMessage + "'");

    }
}