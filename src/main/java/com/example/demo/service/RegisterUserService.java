package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.demo.dto.UserDTO;
import com.example.demo.entity.Users;
import com.example.demo.repository.UserDetailRepository;

@Service
public class RegisterUserService {
	@Autowired
	private UserDetailRepository userDetailRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	
	public String registerUser(UserDTO userDto) {
		
		Users user = new Users();
		
		user.setUsername(userDto.username());
		user.setPassword(passwordEncoder.encode(userDto.password()));
		user.setRole(userDto.role());
		
		userDetailRepository.save(user);
		
		return "Successfully Registered";
		
	}
}
