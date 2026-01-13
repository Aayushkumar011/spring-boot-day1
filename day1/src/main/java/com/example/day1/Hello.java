package com.example.day1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {

    // 1️⃣ Home
    @GetMapping("/")
    public String home() {
        return "Spring is running 🚀";
    }

    // 2️⃣ Hello
    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot 👋";
    }

    // 3️⃣ About
    @GetMapping("/about")
    public String about() {
        return "This is Day 1 of Spring Boot";
    }

    // 4️⃣ Status
    @GetMapping("/status")
    public String status() {
        return "Application status: UP ✅";
    }

    // 5️⃣ Version
    @GetMapping("/version")
    public String version() {
        return "Spring Boot version 3.x";
    }
}
