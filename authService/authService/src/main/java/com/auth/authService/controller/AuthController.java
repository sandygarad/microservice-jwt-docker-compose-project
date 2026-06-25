package com.auth.authService.controller;

import java.util.Collections;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.auth.authService.dao.AuthRequest;
import com.auth.authService.dao.AuthResponse;
import com.auth.authService.model.CustomUser;
import com.auth.authService.service.AuthService;
import com.auth.authService.service.JwtService;

import jakarta.validation.Valid;


@RestController
@Validated
@RequestMapping("/ecomapi/auth")
public class AuthController {

	private final JwtService jwtService;
	private final AuthService authService;
	private final AuthenticationManager authenticationManager;

	public AuthController(JwtService jwtService, AuthService authService, AuthenticationManager authenticationManager) {
		this.jwtService = jwtService;
		this.authService = authService;
		this.authenticationManager = authenticationManager;
	}
	
	@PostMapping("/register")
	public ResponseEntity<AuthResponse> register(@Valid @RequestBody CustomUser customUser) {
		return ResponseEntity.status(HttpStatus.CREATED).body(authService.registerUser(customUser));
	}
	
	@PostMapping("/token")
	public ResponseEntity<AuthResponse> getToken(@Valid @RequestBody AuthRequest request) {
		Authentication authenticated = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
		return ResponseEntity.ok(authService.authenticateUser(
                request.getUsername(),
                request.getPassword()));
	}
	
	@GetMapping("/validate")
	public ResponseEntity<Map<String, Boolean>> validateToken(@RequestParam String token) {
		boolean isValid = jwtService.validateToken(token);
		return ResponseEntity.ok(Collections.singletonMap("isValid", isValid));
		
	}

}
