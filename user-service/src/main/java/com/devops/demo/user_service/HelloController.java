package com.devops.demo.user_service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "User Service is running 🚀";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}
