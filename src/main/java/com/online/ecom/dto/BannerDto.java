package com.online.ecom.dto;

import java.util.List;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BannerDto {
    private UUID id;
    private String title;
    private String description;
//    private String imageUrl;
    private List<String> imageUrls; // ✅ multiple images
    private Boolean isActive;
}
