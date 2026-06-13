package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.UserDTO;
import com.example.demo.service.CheckUserExistService;
import com.example.demo.service.RegisterUserService;

@RestController
public class HomeController {
	@Autowired
	private CheckUserExistService checkUserExistService;
	
	@Autowired
	private RegisterUserService registerUserService;
	
	
	@GetMapping("/home")
	public String home() {
		return "Welcome to home page";
	}
	@PostMapping("/register")
	public String registerUser(@RequestBody UserDTO user) {
		if(checkUserExistService.checkUserExist(user.username())) {
			return "Member already registered";
		}
		return registerUserService.registerUser(user);
	}
}
