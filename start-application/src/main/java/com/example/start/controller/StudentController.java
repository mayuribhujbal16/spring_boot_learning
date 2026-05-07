package com.example.start.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController 
{
	@GetMapping("/welcome")                                      // also here we use @RequestMapping
	public String welcome()
	{
		return "My First Spring Boot Application";
	}

}
