package com.online.ecom.dto;

import java.time.LocalDateTime;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter
@AllArgsConstructor 
@Builder
@NoArgsConstructor 
public class CartDto {
    private UUID id;
    private UUID userId;
    private UUID productId;
    private UUID skuId;
    private Integer quantity;
    private Double price;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private ProductDto productDto; // enrich with product details
    private SkuDto skuDto;         // enrich with SKU details
    private Double totalItemPrice; // price × quantity
}
