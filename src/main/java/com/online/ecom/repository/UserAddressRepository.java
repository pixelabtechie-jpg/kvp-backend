package com.online.ecom.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.online.ecom.model.UserAddress;

@Repository
public interface UserAddressRepository extends JpaRepository<UserAddress, String> {
    List<UserAddress> findByUserId(UUID userId);

    // If your entity has a boolean field "active"
//    Optional<UserAddress> findByUserIdAndActiveTrue(UUID userId);
    Optional<UserAddress> findActiveByUserId(UUID userId);

}
