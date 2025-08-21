package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Todo Spring Boot application.
 * Runs the embedded server and initializes the application context.
 */
@SpringBootApplication
public class TodoApplication {
    /**
     * Application startup method.
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(TodoApplication.class, args);
    }
}
