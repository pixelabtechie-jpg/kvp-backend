package com.online.ecom.dto;

import java.util.List;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {
	    private UUID id;
	    private UUID categoryId;    // ✅ raw FK
	    private UUID subCategoryId; // ✅ raw FK
	    private UUID brandId;       // ✅ raw FK

	    private String categoryName; // ✅ new
	    private String subCategoryName; // ✅ new
	    private String brandName;
	    
	    private String productTitle;
	    private String description;
	    private Double isPrice;
	    private Double wasPrice;

	    private List<SkuDto> skus;  // nested SKUs
	    private List<String> colors;
	    private Integer availableStock;
	    private List<String> images;

	    private String metaTitle;
	    private String metaDesc;
	    private String status;

    
}