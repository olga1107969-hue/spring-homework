package com.example.springdemo;

import com.example.springdemo.service.MessageService;
import org.springframework.stereotype.Component;

@Component
public class MessageProcessor {

    private final MessageService messageService;

    // Конструктор - Spring автоматически передаст сюда нужный сервис
    public MessageProcessor(MessageService messageService) {
        this.messageService = messageService;
        System.out.println("MessageProcessor created with: "
                + messageService.getClass().getSimpleName());
    }

    public void processMessage(String message, String recipient) {
        System.out.println("\n>>> Processing message...");
        messageService.sendMessage(message, recipient);
        System.out.println(">>> Message processed successfully!\n");
    }
}
