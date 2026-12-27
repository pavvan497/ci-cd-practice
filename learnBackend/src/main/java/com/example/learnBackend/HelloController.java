package com.example.learnBackend;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "CI/CD is working!";c
    }
}