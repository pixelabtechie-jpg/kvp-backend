package com.online.ecom.model;

import java.util.List;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue
    private UUID id;

    // Category & Subcategory references
    @Column(name = "category_id")
    private UUID categoryId;          // FK to Category

    @Column(name = "subcategory_id")
    private UUID subCategoryId;       // FK to SubCategory

    @Column(name = "brand_id")
    private UUID brandId;             // FK to Brand

    // Product details
    @Column(name = "product_title")
    private String productTitle;

    @Column(name = "description", length = 2000)
    private String description;

    // Pricing
    @Column(name = "is_price")
    private Double isPrice;           // Current price

    @Column(name = "was_price")
    private Double wasPrice;          // Old price (for discounts)

    // Inventory
//    @Column(name = "skus")
//    private String skus;              // SKU code(s)
    
    // ✅ Relationship + ID hybrid
    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Sku> skus;

    @ElementCollection(fetch = FetchType.EAGER)
    @Column(name = "colors")
    private List<String> colors;

    @ElementCollection(fetch = FetchType.EAGER)
    @Column(name = "images")
    private List<String> images;

    @Column(name = "available_stock")
    private Integer availableStock;


    // SEO fields
    @Column(name = "meta_title")
    private String metaTitle;

    @Column(name = "meta_desc", length = 500)
    private String metaDesc;

    // Status (e.g., ACTIVE, INACTIVE, OUT_OF_STOCK)
    @Column(name = "status")
    private String status;
}
