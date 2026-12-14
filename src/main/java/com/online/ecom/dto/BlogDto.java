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

public class BlogDto {
    private UUID id;
    private String title;
    private String slug;
    private String thumbnailImageUrl;
    private String coverImageUrl;
    private String shortDescription;
    private String fullContent;
    private String metaTitle;
    private String metaDescription;
    private String tags;
    private String category;
    private String author;
    private LocalDateTime publishDate;
    private String status;

    // getters/setters
}
