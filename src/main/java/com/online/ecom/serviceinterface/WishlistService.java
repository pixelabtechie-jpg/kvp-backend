package com.online.ecom.serviceinterface;

import java.util.List;
import java.util.UUID;

import com.online.ecom.dto.WishlistDTO;

public interface WishlistService {
    WishlistDTO addToWishlist(WishlistDTO dto);
    List<WishlistDTO> getWishlistByUser(UUID userId);
    void removeFromWishlist(UUID userId, UUID productId);
}
