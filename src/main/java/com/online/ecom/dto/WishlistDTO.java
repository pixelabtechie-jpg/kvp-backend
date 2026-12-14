package com.online.ecom.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class WishlistDTO {
    private String id;
    private UUID userId;
    private UUID productId;
    private LocalDateTime createdAt;
    private ProductDto productDto;
}
