package com.example.docker.controller;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Spring Boot Docker application is running! Heng adi pa bsdk \n";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Docker!";
    }
}
