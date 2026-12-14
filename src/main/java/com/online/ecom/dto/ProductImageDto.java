package com.online.ecom.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductImageDto {
    private UUID id;
    private UUID productId;
    private UUID skuId;
    private String fileName;
    private String url;
}
