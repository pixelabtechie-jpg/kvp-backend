package com.online.ecom.serviceinterface;

import java.util.List;
import java.util.UUID;

import com.online.ecom.dto.CartDto;
import com.online.ecom.dto.CartSummaryDto;

public interface CartService {
	CartDto addToCart(UUID userId, UUID productId, UUID skuId, Integer quantity);

	void removeFromCart(UUID userId, UUID cartId);

//	List<CartDto> getCartByUser(UUID userId);

//    CartDto moveWishlistItemToCart(UUID userId, UUID wishlistId, Integer quantity);
	CartDto moveWishlistItemToCart(UUID userId, String wishlistId, Integer quantity);

	void removeCartItem(UUID userId, UUID cartId); // remove one item

	void removeCartItems(UUID userId, List<UUID> cartIds); // remove multiple items

	void clearCart(UUID userId); // clear all items
	
	CartSummaryDto getCartByUser(UUID userId);

}
