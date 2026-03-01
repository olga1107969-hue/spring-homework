package com.example.springdemo.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class SmsService implements MessageService {

    @Override
    public void sendMessage(String message, String recipient) {
        System.out.println("--- ОТПРАВЛЯЕМ SMS ---");
        System.out.println("Номер: " + recipient);
        System.out.println("Текст: " + message);
        System.out.println("----------------------");
    }
}
