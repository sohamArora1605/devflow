package com.devflow.authservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AuthServiceApplication {
    public static void main(String[] args) {
        System.out.println("Auth Service is running...");
        // Here you would typically start your web server and initialize your authentication logic
        SpringApplication.run(AuthServiceApplication.class, args);

    }
}
