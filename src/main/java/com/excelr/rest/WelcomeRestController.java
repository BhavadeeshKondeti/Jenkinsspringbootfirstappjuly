package com.excelr.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeRestController {

	
	@GetMapping("/jen")
	public String welcomeMsg()
	{
		String s1="welcome to springboot jenkins app";
		return s1;
	}
}
