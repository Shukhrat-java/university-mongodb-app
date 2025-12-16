package com.example.university;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UniversityApplication {
    public static void main(String[] args) {
        SpringApplication.run(UniversityApplication.class, args);
        System.out.println("The application is running! Available at http://localhost:8080");
        System.out.println("Connecting MongoDB: mongodb://localhost:27017/university_db");
    }
}