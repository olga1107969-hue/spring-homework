package com.example.springdemo.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.example.springdemo")
public class AppConfig {
    // Этот класс указывает Spring, где искать компоненты
}