package com.online.ecom.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "blogs")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Blog {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private String title;
    private String slug;
    private String thumbnailImageUrl;
    private String coverImageUrl;
    private String shortDescription;

    @Lob
    private String fullContent;

    private String metaTitle;
    private String metaDescription;
    private String tags; // comma-separated or JSON
    private String category;
    private String author;

    private LocalDateTime publishDate;
    private String status; // Draft / Published

    // getters/setters
}
