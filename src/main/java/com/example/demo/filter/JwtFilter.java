package com.example.demo.filter;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.demo.service.CustomUserDetailService;
import com.example.demo.util.JwtUtil;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter{
	@Autowired
	JwtUtil jwtUtil;
	@Autowired
	CustomUserDetailService customUserDetailService;
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String header = request.getHeader("Authorization");
		String authToken = null;
		String username = null;
		if(header!=null && header.startsWith("Bearer ")){
			authToken = header.substring(7);
            username = jwtUtil.extractUsername(authToken);
       }
		if(null!=username && SecurityContextHolder.getContext().getAuthentication()==null) {
			UserDetails userDetail = customUserDetailService.loadUserByUsername(username);
			if(jwtUtil.validateToken(username,userDetail,authToken)) {
				UsernamePasswordAuthenticationToken userToken = new UsernamePasswordAuthenticationToken(userDetail, null, userDetail.getAuthorities());
				userToken.setDetails(new WebAuthenticationDetails(request));
				SecurityContextHolder.getContext().setAuthentication(userToken);
				
			}
		}
		filterChain.doFilter(request, response);
		
	}

}
