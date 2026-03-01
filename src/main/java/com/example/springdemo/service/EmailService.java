package com.example.springdemo.service;

import org.springframework.stereotype.Component;
// тест
@Component
public class EmailService implements MessageService {

    public EmailService() {
        System.out.println("EmailService bean created!");
    }

    @Override
    public void sendMessage(String message, String recipient) {
        System.out.println("\n=== Sending Email ===");
        System.out.println("To: " + recipient);
        System.out.println("Message: " + message);
        System.out.println("===================\n");
    }
}