package com.example.springdemo;

import com.example.springdemo.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Application {

    public static void main(String[] args) {
        System.out.println("=== Starting Spring Application ===\n");

        // 1. Создаем Spring контейнер (ApplicationContext)
        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("\n=== Spring Container Initialized ===\n");

        // 2. Получаем bean из контейнера
        MessageProcessor processor = context.getBean(MessageProcessor.class);

        // 3. Используем bean
        processor.processMessage(
                "Hello from Spring Framework!",
                "student@example.com"
        );

        // 4. Закрываем контейнер (освобождаем ресурсы)
        ((AnnotationConfigApplicationContext) context).close();

        System.out.println("=== Application Finished ===");
    }
}
