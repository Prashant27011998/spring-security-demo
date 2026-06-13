package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.repository.UserDetailRepository;

@Service
public class CheckUserExistService {
	@Autowired
	private UserDetailRepository userDetailRepository;
	
	public boolean checkUserExist(String username) {
		if(userDetailRepository.findByUsername(username).isPresent()) {
			return true;
		}
		return false;
	}
	
}
