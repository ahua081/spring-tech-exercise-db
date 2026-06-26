package com.example.spring_tech_exercise;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // Andy was here
    @GetMapping("/")
    public String home() {
        return "Hello Spring Boot! My framework is working 🎉"; // Andy was here
    }
}