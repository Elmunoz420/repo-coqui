package com.formapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class for the Form API Backend
 * 
 * This is the entry point of the Spring Boot application.
 * The @SpringBootApplication annotation enables auto-configuration,
 * component scanning, and configuration.
 * 
 * The application runs on port 8080 by default.
 * 
 * @author University Student
 * @version 1.0
 */
@SpringBootApplication
public class FormApiApplication {

    /**
     * Main method that starts the Spring Boot application
     * 
     * @param args command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(FormApiApplication.class, args);
        System.out.println("===================================");
        System.out.println("Form API Backend is running!");
        System.out.println("Server: http://localhost:8080");
        System.out.println("===================================");
    }
}
