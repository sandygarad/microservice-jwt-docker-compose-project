package com.auth.authService.service;

import java.security.Key;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.auth.authService.exception.TokenGenerationException;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Service
public class JwtService {
	
	@Value("${SECRET.value}")
	private String secret;
	
	public boolean validateToken(String token) {
		try {
			Jwts.parserBuilder().setSigningKey(getKey()).build().parseClaimsJws(token);
			return true;
		}catch(JwtException e) {
			throw new JwtException("Token is not valid");
		}
	}

	private Key getKey() {
		byte [] keyBytes = Decoders.BASE64.decode(secret);
		
		return Keys.hmacShaKeyFor(keyBytes);
	}
	
	public String generateToken(String username, String userEmail) {
		try {
		Map<String, Object> claims = new HashMap<String, Object>();
		claims.put("email", userEmail);
		return createToken(claims,username);
		}catch(JwtException | IllegalArgumentException ex) {
			throw new TokenGenerationException("Unable to generate Authentication token", ex);
		}
	}

	public String createToken(Map<String, Object> claims, String username) {
		return Jwts.builder().setClaims(claims)
			.setIssuedAt(new Date(System.currentTimeMillis()))
			.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 5))
			.setSubject(username)
			.signWith(getKey(), SignatureAlgorithm.HS256)
			.compact();	
	}
}
