package com.online.ecom.dto;

import java.util.List;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class BrandDto {
    private UUID id;
    private String name;
    private String description;
    private List<UUID> productIds;
}
