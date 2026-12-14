package com.online.ecom.dto;

import java.util.List;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Builder;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor
@Builder
public class SkuDto {
    private UUID id;
    private String skuCode;
    private List<SkuAttributeDto> attributes;
    private Double price;
    private Integer stockQuantity;
    private UUID productId;
	private String hexCode;

    // ✅ For input: List of image URLs to associate with this SKU
    private List<String> imageUrls;
    
    // ✅ For input: List of image file names (optional, can be derived from URLs)
    private List<String> imageFileNames;

    // ✅ For output: detailed image information
    private List<ProductImageDto> imageDtos;
    
    // ✅ For attribute value IDs (output only)
    private List<String> attributeValueIds;
}