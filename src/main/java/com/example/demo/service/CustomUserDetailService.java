package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.repository.UserDetailRepository;

@Service
public class CustomUserDetailService implements UserDetailsService{
	@Autowired
	private UserDetailRepository userDetailRepository;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		// TODO Auto-generated method stub
		return userDetailRepository.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("User not found"));
	}

}
