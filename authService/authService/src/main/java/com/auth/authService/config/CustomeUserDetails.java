package com.auth.authService.config;

import java.util.Collection;
import java.util.Collections;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.auth.authService.model.CustomUser;

public class CustomeUserDetails implements UserDetails {

	private String username;
	private String password;
	
	public CustomeUserDetails(CustomUser details) {
		this.username = details.getUsername();
		this.password = details.getPassword();
	}

	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return Collections.singleton(new SimpleGrantedAuthority("EMPLOYEE"));
	}

	@Override
	public @Nullable String getPassword() {
		
		return password;
	}

	@Override
	public String getUsername() {
		return username;
	}

}
