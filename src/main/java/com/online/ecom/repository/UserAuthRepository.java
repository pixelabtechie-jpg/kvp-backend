package com.online.ecom.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.online.ecom.model.UserAuth;



public interface UserAuthRepository extends JpaRepository<UserAuth, UUID> {
	
	@Query("select u from UserAuth u where u.user.id = :userId")
	Optional<UserAuth> getUser(UUID userId);

	Optional<UserAuth> findByAuthProviderId(String authProviderId);
   
}



