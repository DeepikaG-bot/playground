package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class GreetingService {

	public String getGreeting() {
		return "Hello from Spring Boot Service!";
	}

	public String getGreeting(String name) {
		return "Hello, " + name + "!";
	}

}
