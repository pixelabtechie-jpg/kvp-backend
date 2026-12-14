package com.online.ecom.dto;

import java.util.List;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CategoryDto {
    private UUID id;
    private String name;
    private String description;
    // Optional: list of subcategory IDs or names if you want to expose them
    private List<UUID> subCategoryIds;
    private List<String> subCategoryNames;
}