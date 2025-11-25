package com.example.service;

import com.example.model.User;

public class EmailService {
    
    public void sendWelcomeEmail(User user) {
        // Simulates sending an email
        System.out.println("Sending welcome email to: " + user.getEmail());
    }

    public void sendNotification(String email, String message) {
        // Simulates sending a notification
        if(isEmailValid(email)==false){
            throw new IllegalArgumentException("Invalid email address");
        }
        System.out.println("Sending notification to: " + email + " with message: " + message);
    }

    public boolean isEmailValid(String email) {
        if (email == null || !email.contains("@")) {
            return false;
        }
        int atIndex = email.indexOf("@");
        String domain = email.substring(atIndex + 1);
        return domain.contains(".");
    }
}
