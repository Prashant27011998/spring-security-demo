package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.AuthDTO;
import com.example.demo.util.JwtUtil;

@RestController
public class AuthController {
	
	@Autowired
	JwtUtil jwtUtil;
	
	@Autowired
	AuthenticationManager authManager;
	
	@PostMapping("/generateToken")
	public String authenticate(@RequestBody AuthDTO authRequest) {
		
		try {
			authManager.authenticate(new UsernamePasswordAuthenticationToken(authRequest.username(), authRequest.password()));
			return jwtUtil.generateToken(authRequest.username());
			
		}catch(Exception e) {
			throw new UsernameNotFoundException("Invalid credentials");
		}
		
	}
}
