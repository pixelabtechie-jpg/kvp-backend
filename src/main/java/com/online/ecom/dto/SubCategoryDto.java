package com.online.ecom.dto;

import java.util.List;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class SubCategoryDto {
    private UUID id;
    private String name;
    private String description;
    private UUID categoryId;             // FK reference to Category
    private UUID parentSubCategoryId;    // FK reference to parent SubCategory
    private List<UUID> productIds;       // products under this subcategory
    private List<SubCategoryDto> children; // optional: nested subcategories
}

