package com.apigatway3.apigatway_service3.utils;

import java.security.Key;
import java.util.Base64;
import java.util.function.Function;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
	
	@Value("${SECRET.value}")
	private String secreKey;
	
	public void validateToken(String token) {
		Jwts.parserBuilder()
			.setSigningKey(getKey())
			.build()
			.parseClaimsJws(token);
		
	}
	private Key getKey() {
		byte[] keyBytes = Decoders.BASE64.decode(secreKey);
		return Keys.hmacShaKeyFor(keyBytes);
	}
	
	public String extractUserName(String token) {
		return extractClaim(token, Claims::getSubject);
	}
	private <T> T extractClaim(String token, Function<Claims, T> claimResolver) {
		Claims claims = extractAllClaims(token);
		return claimResolver.apply(claims);
	}
	private Claims extractAllClaims(String token) {
		return Jwts.parserBuilder()
				   .setSigningKey(getKey())
				   .build()
				   .parseClaimsJws(token)
				   .getBody();
	}
	public String extractEmail(String token) {
		return extractClaim(token, claim -> claim.get("email", String.class));
	}
	

}
