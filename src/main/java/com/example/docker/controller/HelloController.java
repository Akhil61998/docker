package com.example.docker.controller;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/")
    public String home() {
        return "Spring Boot Docker application is running! \n";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Docker!";
    }

    @GetMapping("/akshay")
    public String akshay(){
	    return "Heng adi pa akshay bsdk";
    }
    @GetMapping("/maddy")
    public String maddy(){
	    return "Heng adi pa bsdk !.. uta aat illa";
    }

    @GetMapping("/nikhil")
    public String nik(){
	    return "yen madati pa savkar ";
    }


}
