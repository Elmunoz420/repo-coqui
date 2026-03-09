package com.formapi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * CorsConfig - CORS Configuration
 * 
 * This configuration class enables Cross-Origin Resource Sharing (CORS),
 * which allows the frontend application running on a different origin
 * (e.g., localhost:3000) to make requests to this backend API (localhost:8080).
 * 
 * Without CORS configuration, browsers block cross-origin requests
 * for security reasons.
 * 
 * The @Configuration annotation indicates that this class provides
 * Spring configuration.
 * 
 * @author University Student
 * @version 1.0
 */
@Configuration
public class CorsConfig {

    /**
     * Configures CORS mappings for the application.
     * 
     * This method creates a WebMvcConfigurer bean that customizes the
     * Spring MVC configuration to allow cross-origin requests.
     * 
     * Configuration details:
     * - Allowed Origin: http://localhost:3000 (React frontend)
     * - Allowed Methods: GET, POST, PUT, DELETE, OPTIONS
     * - Allowed Headers: All headers (*)
     * - Allow Credentials: true (allows cookies and authentication headers)
     * 
     * @return WebMvcConfigurer with CORS configuration
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**") // Apply CORS to all endpoints
                        .allowedOrigins("http://localhost:3000") // Allow React frontend
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") // Allow these HTTP methods
                        .allowedHeaders("*") // Allow all headers
                        .allowCredentials(true); // Allow credentials (cookies, authorization headers)
            }
        };
    }
}
