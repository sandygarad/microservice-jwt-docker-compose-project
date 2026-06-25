package com.auth.authService.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.auth.authService.model.CustomUser;

@Repository
public interface UserRepository extends JpaRepository<CustomUser, Integer> {
	
	Optional<CustomUser> findByUsername(String username);
	//boolean existByUsername(String username);

}
