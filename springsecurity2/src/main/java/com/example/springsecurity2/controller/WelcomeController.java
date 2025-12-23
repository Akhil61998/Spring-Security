package com.example.springsecurity2.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping("/welcome")
    public String sayWelcome(){
        return "Welcome to Spring with security 1";
    }

    @GetMapping("/hi")
    public String sayHi(){
        return "Hi there";
    }


}
