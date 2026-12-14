package com.online.ecom.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.online.ecom.dto.ApiResponse;
import com.online.ecom.dto.WishlistDTO;
import com.online.ecom.serviceinterface.WishlistService;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {

    private final WishlistService service;

    public WishlistController(WishlistService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<WishlistDTO>> addToWishlist(@RequestBody WishlistDTO dto) {
        WishlistDTO saved = service.addToWishlist(dto);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Product added to wishlist", saved));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<List<WishlistDTO>>> getWishlist(@PathVariable UUID userId) {
        List<WishlistDTO> wishlist = service.getWishlistByUser(userId);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Fetched wishlist", wishlist));
    }

    @DeleteMapping("/{userId}/{productId}")
    public ResponseEntity<ApiResponse<Void>> removeFromWishlist(@PathVariable UUID userId,
                                                                @PathVariable UUID productId) {
        service.removeFromWishlist(userId, productId);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Product removed from wishlist", null));
    }
}
