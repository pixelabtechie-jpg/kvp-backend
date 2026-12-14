package com.online.ecom.controller;
import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.online.ecom.dto.ApiResponse;
import com.online.ecom.dto.TagProductDto;
import com.online.ecom.model.Product;
import com.online.ecom.model.Tag;
import com.online.ecom.serviceinterface.TagProductService;
@RestController
@RequestMapping("/api/tag-products")
public class TagProductController {

    private final TagProductService service;

    public TagProductController(TagProductService service) {
        this.service = service;
    }

    @PostMapping("/assign")
    public ResponseEntity<ApiResponse<Void>> assignProductsToTag(@RequestBody TagProductDto dto) {
        service.assignProductsToTag(dto);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Products assigned to tag successfully", null));
    }

    @GetMapping("/tag/{tagId}/products")
    public ResponseEntity<ApiResponse<List<Product>>> getProductsByTag(@PathVariable UUID tagId) {
        List<Product> products = service.getProductsByTag(tagId);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Products fetched successfully", products));
    }

    @GetMapping("/product/{productId}/tags")
    public ResponseEntity<ApiResponse<List<Tag>>> getTagsByProduct(@PathVariable UUID productId) {
        List<Tag> tags = service.getTagsByProduct(productId);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Tags fetched successfully", tags));
    }

    @DeleteMapping("/{mappingId}")
    public ResponseEntity<ApiResponse<Void>> deleteMappingById(@PathVariable UUID mappingId) {
        service.deleteMappingById(mappingId);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Mapping deleted successfully", null));
    }

    @DeleteMapping("/tag/{tagId}")
    public ResponseEntity<ApiResponse<Void>> deleteMappingsByTag(@PathVariable UUID tagId) {
        service.deleteMappingsByTagId(tagId);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "All mappings for tag deleted", null));
    }

    @DeleteMapping("/product/{productId}")
    public ResponseEntity<ApiResponse<Void>> deleteMappingsByProduct(@PathVariable UUID productId) {
        service.deleteMappingsByProductId(productId);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "All mappings for product deleted", null));
    }
}
