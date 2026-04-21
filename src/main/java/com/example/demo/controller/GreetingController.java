package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.service.GreetingService;

@RestController
public class GreetingController {

	@Autowired
	private GreetingService greetingService;

	@GetMapping("/greeting")
	public String getGreeting() {
		return greetingService.getGreeting();
	}

	@GetMapping("/greeting/personalized")
	public String getPersonalizedGreeting(@RequestParam(value = "name", defaultValue = "World") String name) {
		return greetingService.getGreeting(name);
	}

}
