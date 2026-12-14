package com.online.ecom.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.online.ecom.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

	Optional<User> findByUsername(String username);

	Optional<User> findByPhoneNumber(String phoneNumber);
	
	Optional<User> findByEmail(String email);
	
	Optional<User> findByEmailOrPhoneNumber(String email, String phoneNumber);

	boolean existsByEmailOrPhoneNumber(String email, String phoneNumber);

	
	


    
//	List<User> findMatchingPlayers(String sportType, String skillLevel, String preferredLocation);


}
