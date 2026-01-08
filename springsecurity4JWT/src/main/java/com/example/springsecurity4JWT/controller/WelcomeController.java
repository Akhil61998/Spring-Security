package com.example.springsecurity4JWT.controller;


import com.example.springsecurity4JWT.entity.Customer;
import com.example.springsecurity4JWT.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class WelcomeController {
    private final CustomerRepository customerRepository;

    @GetMapping("/welcome")
    public String sayWelcome(){
        return "Welcome to Spring with security 1";
    }

    @GetMapping("/hi")
    public String sayHi(){
        return "Hi there";
    }

    @RequestMapping("/user")
    public Customer getUserDetailsAfterLogin(Authentication authentication) {
        Optional<Customer> optionalCustomer = customerRepository.findByEmail(authentication.getName());
        return optionalCustomer.orElse(null);
    }

    @GetMapping("/login")
    public String login(Authentication authentication) {
        return "Login successful for " + authentication.getName();
    }
}
