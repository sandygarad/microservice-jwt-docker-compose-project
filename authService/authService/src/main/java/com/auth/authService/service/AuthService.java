package com.auth.authService.service;

import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.auth.authService.config.AuthConfig;
import com.auth.authService.dao.AuthResponse;
import com.auth.authService.exception.InvalidCredentialsException;
import com.auth.authService.exception.InvalidTokenException;
import com.auth.authService.exception.UserAllReadyPresentException;
import com.auth.authService.model.CustomUser;
import com.auth.authService.repository.UserRepository;

import io.jsonwebtoken.JwtException;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AuthService {
	private static final org.slf4j.Logger log = LoggerFactory.getLogger(AuthService.class);
	
	private final UserRepository repository;
	private final JwtService jwtService;
	private final AuthConfig config;
	public AuthService(UserRepository repository, JwtService jwtService,AuthConfig config) {
		this.repository = repository;
		this.jwtService = jwtService;
		this.config = config;
	}
	
	@Transactional
	public AuthResponse registerUser(CustomUser customUser) {
	
		log.info("Registration request received for user with username : {} " , customUser.getUsername());
		if(repository.findByUsername(customUser.getUsername()).isPresent()) {
			log.warn("Registration failed. Username already exist {}", customUser.getUsername());
			throw new UserAllReadyPresentException("User already present with username " + customUser.getUsername());
		}
		
		customUser.setPassword(config.passwordEncoder().encode(customUser.getPassword()));
		CustomUser savedUser = repository.save(customUser);
		String token = jwtService.generateToken(customUser.getUsername(), customUser.getEmail());
		log.info("User registered successfully. username={}",
                savedUser.getUsername());
		
		return new AuthResponse(token, savedUser.getUsername(), savedUser.getEmail());
	}
	
	
	
	public AuthResponse authenticateUser(String username, String password) {
		log.info("Attempting to Authenticate user with username {} ", username);
		CustomUser user = repository.findByUsername(username)
									.orElseThrow(() -> {
										log.warn("Authentication failed: invalid username {}. " + username);
										return new InvalidCredentialsException("Invalid username or password");
									});
		if(!config.passwordEncoder().matches(password, user.getPassword())) {
			log.warn("Password does not match for the user with username {}. ", username);
			throw new InvalidCredentialsException("Invalid username or password");
		}
		String token = jwtService.generateToken(username, user.getEmail());
		log.info("User authenticated successfully with username {} " + username);
		return new AuthResponse(token, user.getUsername(), user.getEmail());
	}
	
	public void validatingToken(String token) {
		log.info("validating token {} " + token);
		try {
		jwtService.validateToken(token);
		}catch(JwtException ex) {
			log.error("JWT validation failed:", ex);
			throw new InvalidTokenException("Invalid or Token expired", ex);
		}
		log.info("Token validated successfully {} " + token);
	}
}
