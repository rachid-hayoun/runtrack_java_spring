package com.example.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {

    @Value("Hello world")
    private String greetingMessage;
    
    @GetMapping("/")
    public String home() {
        return greetingMessage;
    } 
}