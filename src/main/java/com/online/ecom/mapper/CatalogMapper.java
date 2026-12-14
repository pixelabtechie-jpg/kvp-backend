package com.online.ecom.mapper;

import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.online.ecom.dto.BrandDto;
import com.online.ecom.dto.CategoryDto;
import com.online.ecom.dto.ProductDto;
import com.online.ecom.dto.SkuAttributeDto;
import com.online.ecom.dto.SkuDto;
import com.online.ecom.dto.SubCategoryDto;
import com.online.ecom.model.Brand;
import com.online.ecom.model.Category;
import com.online.ecom.model.Product;
import com.online.ecom.model.Sku;
import com.online.ecom.model.SkuAttribute;
import com.online.ecom.model.SubCategory;

@Component
public class CatalogMapper {

    // ---------------- CATEGORY ----------------
    public Category toCategoryEntity(CategoryDto dto) {
        Category category = new Category();
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        return category;
    }

    public CategoryDto toCategoryDto(Category category, List<SubCategory> subCategories) {
        List<UUID> subCategoryIds = subCategories != null
                ? subCategories.stream().map(SubCategory::getId).collect(Collectors.toList())
                : Collections.emptyList();
        return new CategoryDto(category.getId(), category.getName(), category.getDescription(), subCategoryIds, null);
    }

    public void updateCategoryEntity(Category category, CategoryDto dto) {
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
    }

    // ---------------- SUBCATEGORY ----------------
    public SubCategory toSubCategoryEntity(SubCategoryDto dto, UUID categoryId) {
        SubCategory subCategory = new SubCategory();
        subCategory.setName(dto.getName());
        subCategory.setDescription(dto.getDescription());
        subCategory.setCategoryId(categoryId);
        return subCategory;
    }

    public SubCategoryDto toSubCategoryDto(SubCategory subCategory) {
        List<SubCategoryDto> childDtos = subCategory.getChildren() != null
                ? subCategory.getChildren().stream()
                    .map(this::toSubCategoryDto) // recursive mapping
                    .collect(Collectors.toList())
                : Collections.emptyList();

        return new SubCategoryDto(
            subCategory.getId(),
            subCategory.getName(),
            subCategory.getDescription(),
            subCategory.getCategoryId(),
            subCategory.getParentSubCategoryId(),
            Collections.emptyList(),   // productIds for now
            childDtos                  //  mapped children
        );
    }



    public void updateSubCategoryEntity(SubCategory subCategory, SubCategoryDto dto) {
        subCategory.setName(dto.getName());
        subCategory.setDescription(dto.getDescription());
    }

    // ---------------- BRAND ----------------
    public Brand toBrandEntity(BrandDto dto) {
        Brand brand = new Brand();
        brand.setName(dto.getName());
        brand.setDescription(dto.getDescription());
        return brand;
    }

    public BrandDto toBrandDto(Brand brand) {
        return new BrandDto(brand.getId(), brand.getName(), brand.getDescription(), Collections.emptyList());
    }

    public void updateBrandEntity(Brand brand, BrandDto dto) {
        brand.setName(dto.getName());
        brand.setDescription(dto.getDescription());
    }

    // ---------------- PRODUCT ----------------
    public Product toProductEntity(ProductDto dto, UUID categoryId, UUID subCategoryId, UUID brandId) {
        Product product = new Product();
        product.setCategoryId(categoryId);
        product.setSubCategoryId(subCategoryId);
        product.setBrandId(brandId);

        product.setProductTitle(dto.getProductTitle());
        product.setDescription(dto.getDescription());
        product.setIsPrice(dto.getIsPrice());
        product.setWasPrice(dto.getWasPrice());
        product.setColors(dto.getColors());
        product.setAvailableStock(dto.getAvailableStock());
        product.setImages(dto.getImages());
        product.setMetaTitle(dto.getMetaTitle());
        product.setMetaDesc(dto.getMetaDesc());
        product.setStatus(dto.getStatus());

        return product;
    }

    public ProductDto toProductDto(Product product, String categoryName, String subCategoryName, String brandName) {
        List<SkuDto> skuDtos = product.getSkus() != null
                ? product.getSkus().stream().map(this::toSkuDto).collect(Collectors.toList())
                : Collections.emptyList();

        return new ProductDto(
            product.getId(),
            product.getCategoryId(),
            product.getSubCategoryId(),
            product.getBrandId(),
            categoryName,
            subCategoryName,
            brandName,
            product.getProductTitle(),
            product.getDescription(),
            product.getIsPrice(),
            product.getWasPrice(),
            skuDtos,
            product.getColors(),
            product.getAvailableStock(),
            product.getImages(),
            product.getMetaTitle(),
            product.getMetaDesc(),
            product.getStatus()
        );
    }



    public void updateProductEntity(Product product, ProductDto dto) {
        product.setCategoryId(dto.getCategoryId());
        product.setSubCategoryId(dto.getSubCategoryId());
        product.setBrandId(dto.getBrandId());
        product.setProductTitle(dto.getProductTitle());
        product.setDescription(dto.getDescription());
        product.setIsPrice(dto.getIsPrice());
        product.setWasPrice(dto.getWasPrice());
        product.setColors(dto.getColors());
        product.setAvailableStock(dto.getAvailableStock());
        product.setImages(dto.getImages());
        product.setMetaTitle(dto.getMetaTitle());
        product.setMetaDesc(dto.getMetaDesc());
        product.setStatus(dto.getStatus());
    }

    // ---------------- SKU ----------------
    public Sku toSkuEntity(SkuDto dto, UUID productId) {
        Sku sku = new Sku();
        sku.setSkuCode(dto.getSkuCode());
        sku.setPrice(dto.getPrice());
        sku.setStockQuantity(dto.getStockQuantity());
        sku.setProductId(productId);
        return sku;
    }

    public SkuDto toSkuDto(Sku sku) {
        List<SkuAttributeDto> attributeDtos = sku.getAttributes() != null
                ? sku.getAttributes().stream()
                    .map(attr -> new SkuAttributeDto(
                            attr.getId(),
                            attr.getAttribute().getId(),
                            attr.getAttribute().getName(),
                            attr.getSku().getId(),
                            List.of(attr.getValue())
                    ))
                    .collect(Collectors.toList())
                : Collections.emptyList();

        List<String> attributeValueIds = sku.getAttributes() != null
                ? sku.getAttributes().stream()
                    .map(SkuAttribute::getValue)
                    .collect(Collectors.toList())
                : Collections.emptyList();

        return SkuDto.builder()
                .id(sku.getId())
                .skuCode(sku.getSkuCode())
                .attributes(attributeDtos)
                .price(sku.getPrice())
                .stockQuantity(sku.getStockQuantity())
                .productId(sku.getProductId())
                .attributeValueIds(attributeValueIds)
//                .images(Collections.emptyList())       // or fetch from ProductImageService
                .imageDtos(Collections.emptyList())    // or fetch from ProductImageService
                .build();
    }



    public void updateSkuEntity(Sku sku, SkuDto dto) {
        sku.setSkuCode(dto.getSkuCode());
        sku.setPrice(dto.getPrice());
        sku.setStockQuantity(dto.getStockQuantity());
    }
    
 // ---------------- SKU ATTRIBUTE ----------------
//    public SkuAttributeDto toSkuAttributeDto(SkuAttribute attr) {
//        return new SkuAttributeDto(
//            attr.getId(),
//            attr.getAttribute().getId(),
//            attr.getAttribute().getName(),
//            attr.getValue(),
//            attr.getSkuId()
//        );
//    }
}
