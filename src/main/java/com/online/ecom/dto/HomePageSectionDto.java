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
public class HomePageSectionDto {
    private UUID id;
    private String title;
    private String description;
//    private UUID productId;
    private SectionDto section;   // ✅ nested section info
    private Integer displayOrder;
    private Boolean isActive;
    
//   List of product IDs 
    private List<UUID> productIds; 
    //  Full product details (resolved in service) 
    private List<ProductDto> products;
}
