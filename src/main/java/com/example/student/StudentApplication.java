package com.example.student;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@SpringBootApplication
public class StudentApplication {

    public static void main(String[] args) {
        SpringApplication.run(StudentApplication.class, args);
    }

    /**
     * Configuration to enable definitive CORS (Cross-Origin Resource Sharing).
     * This explicitly allows common local development origins to fix the "Access-Control-Allow-Origin" error.
     */
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/api/**") // Apply this policy to all /api endpoints
                        .allowedOrigins(
                            "http://localhost:3000",
                            "http://localhost:8080",
                            "http://localhost:5500",
                            "http://127.0.0.1:5500", // Your specific origin
                            "http://127.0.0.1:8080",
                            "null"
                        ) 
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") 
                        .allowedHeaders("*")
                        .allowCredentials(false) 
                        .maxAge(3600); // Cache preflight response for 1 hour
            }
        };
    }
}