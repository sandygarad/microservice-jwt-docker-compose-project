package com.auth.authService.config;

import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;
import com.auth.authService.exception.UsernameNotFoundException;
import com.auth.authService.model.CustomUser;
import com.auth.authService.repository.UserRepository;

@Component
public class CustomeUserDetailsService implements UserDetailsService {

	@Autowired
	UserRepository repository;
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Optional<CustomUser> credentials = repository.findByUsername(username);
		return credentials.map(CustomeUserDetails::new)
						  .orElseThrow(() -> new UsernameNotFoundException("User not found with name : " + username));
	}

}
