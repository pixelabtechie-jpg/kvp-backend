package com.online.ecom.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.online.ecom.model.Wishlist;

@Repository
public interface WishlistRepository extends JpaRepository<Wishlist, String> {

    // Get all wishlist items for a user
    List<Wishlist> findByUserId(UUID userId);

    // Check if a product is already in the user's wishlist
    Optional<Wishlist> findByUserIdAndProductId(UUID userId, UUID productId);

    // Remove a product from wishlist
    void deleteByUserIdAndProductId(UUID userId, UUID productId);
}
