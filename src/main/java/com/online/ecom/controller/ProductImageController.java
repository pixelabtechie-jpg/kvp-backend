package com.online.ecom.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.online.ecom.dto.ApiResponse;
import com.online.ecom.dto.ProductImageDto;
import com.online.ecom.serviceinterface.ProductImageService;

@RestController
@RequestMapping("/api/product-images")
public class ProductImageController {

    private final ProductImageService service;

    public ProductImageController(ProductImageService service) {
        this.service = service;
    }

    @PostMapping("/{productId}/single-image/upload")
    public ResponseEntity<ApiResponse<ProductImageDto>> uploadImage(
            @PathVariable UUID productId,
            @RequestParam("file") MultipartFile file) {

        ProductImageDto dto = service.uploadImage(productId, file);
        return ResponseEntity.ok(new ApiResponse<>(201, "SUCCESS", "Image uploaded successfully", dto));
    }
    
    
    @PostMapping("/{productId}/upload")
    public ResponseEntity<ApiResponse<List<ProductImageDto>>> uploadImages(
            @PathVariable UUID productId,
            @RequestParam("files") List<MultipartFile> files) {

        List<ProductImageDto> dtos = service.uploadImages(productId, files);
        return ResponseEntity.ok(new ApiResponse<>(201, "SUCCESS", "Images uploaded successfully", dtos));
    }


    @GetMapping("/{imageId}/download")
    public ResponseEntity<byte[]> downloadImage(@PathVariable UUID imageId) {
        byte[] data = service.downloadImage(imageId);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG) // or detect dynamically
                .body(data);
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<ApiResponse<List<ProductImageDto>>> getImagesByProduct(@PathVariable UUID productId) {
        List<ProductImageDto> images = service.getImagesByProduct(productId);
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "Images fetched successfully", images));
    }
}
