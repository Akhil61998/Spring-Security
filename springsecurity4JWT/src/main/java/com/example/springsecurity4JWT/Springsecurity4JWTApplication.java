package com.example.springsecurity4JWT;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

@SpringBootApplication
@EnableWebSecurity
public class Springsecurity4JWTApplication {

	public static void main(String[] args) {
		SpringApplication.run(Springsecurity4JWTApplication.class, args);
	}

}
