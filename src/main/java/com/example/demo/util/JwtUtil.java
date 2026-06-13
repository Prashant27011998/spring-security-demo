package com.example.demo.util;
import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	private final String secret = "My Secret is mine and I wont share --- :P";
	private final SecretKey keys = Keys.hmacShaKeyFor(secret.getBytes());
	public String generateToken(String username){
		return Jwts.builder()
				.setSubject(username)
				.setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis()+1000*60*1))
				.signWith(keys, SignatureAlgorithm.HS256)
				.compact();
	}
	
	public Claims extractClaims(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(keys)
				.build()
				.parseClaimsJws(token)
				.getBody();
	}
	
	public String extractUsername(String token) {
		Claims claim = extractClaims(token);
		return claim.getSubject();
	}
	
	public Date extractExpiryTime(String token) {
		Claims claim = extractClaims(token);
		return claim.getExpiration();
	}
	
	public boolean validateToken(String username, UserDetails userDetails, String token) {
		if(userDetails.getUsername().equals(username) && !isTokenExpired(token)) {
			return true;
		}
		return false;
	}
	 private boolean isTokenExpired(String token) {
	     return extractClaims(token).getExpiration().before(new Date());
	 }
}
