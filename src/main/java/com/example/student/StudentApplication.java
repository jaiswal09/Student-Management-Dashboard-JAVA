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
	 * Configuration to enable aggressive CORS (Cross-Origin Resource Sharing).
	 * We add maxAge to help cache the preflight response, which is often 
	 * necessary for non-simple methods like PUT and DELETE when running a 
	 * local HTML client (file://).
	 */
	@Bean
	public WebMvcConfigurer corsConfigurer() {
		return new WebMvcConfigurer() {
			@Override
			public void addCorsMappings(CorsRegistry registry) {
				registry.addMapping("/api/**") // Apply this policy to all /api endpoints
						.allowedOrigins("*") 
						.allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS") 
						.allowedHeaders("*")
						.allowCredentials(false) 
						.maxAge(3600); // Cache preflight response for 1 hour
			}
		};
	}
}
