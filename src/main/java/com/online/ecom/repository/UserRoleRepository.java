package com.online.ecom.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.online.ecom.model.UserRole;


public interface UserRoleRepository extends JpaRepository<UserRole, UUID> {
   
}


