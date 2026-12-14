package com.online.ecom.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.online.ecom.dto.ApiResponse;
import com.online.ecom.dto.CartDto;
import com.online.ecom.dto.CartSummaryDto;
import com.online.ecom.serviceinterface.CartService;

@RestController
@RequestMapping("/api/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<CartDto>> addToCart(@RequestParam UUID userId,
                                                          @RequestParam UUID productId,
                                                          @RequestParam(required = false) UUID skuId,
                                                          @RequestParam Integer quantity) {
        CartDto cartDto = cartService.addToCart(userId, productId, skuId, quantity);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Added to cart", cartDto));
    }

    @DeleteMapping("/{cartId}")
    public ResponseEntity<ApiResponse<Void>> removeFromCart(@PathVariable UUID cartId,
                                                            @RequestParam UUID userId) {
        cartService.removeFromCart(userId, cartId);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Removed from cart", null));
    }

//    @GetMapping("/{userId}")
//    public ResponseEntity<ApiResponse<List<CartDto>>> getCart(@PathVariable UUID userId) {
//        List<CartDto> cartItems = cartService.getCartByUser(userId);
//        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Fetched cart items", cartItems));
//    }
    
    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<CartSummaryDto>> getCart(@PathVariable UUID userId) {
        CartSummaryDto cartSummary = cartService.getCartByUser(userId);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Fetched cart items", cartSummary));
    }


    @PostMapping("/move-wishlist/{wishlistId}")
    public ResponseEntity<ApiResponse<CartDto>> moveWishlistToCart(@PathVariable String wishlistId,
                                                                   @RequestParam UUID userId,
                                                                   @RequestParam Integer quantity) {
        CartDto cartDto = cartService.moveWishlistItemToCart(userId, wishlistId, quantity);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Moved wishlist item to cart", cartDto));
    }
    
    @DeleteMapping("/remove-multiple")
    public ResponseEntity<ApiResponse<Void>> removeMultipleCartItems(@RequestParam UUID userId,
                                                                     @RequestParam List<UUID> cartIds) {
        cartService.removeCartItems(userId, cartIds);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Selected cart items removed", null));
    }
    
    @DeleteMapping("/{cartId}/remove")
    public ResponseEntity<ApiResponse<Void>> removeCartItem(@PathVariable UUID cartId,
                                                            @RequestParam UUID userId) {
        cartService.removeCartItem(userId, cartId);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Cart item removed", null));
    }

    @DeleteMapping("/{userId}/clear")
    public ResponseEntity<ApiResponse<Void>> clearCart(@PathVariable UUID userId) {
        cartService.clearCart(userId);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Cart cleared", null));
    }


}
