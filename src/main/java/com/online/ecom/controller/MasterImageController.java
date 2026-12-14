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
import com.online.ecom.dto.MasterImageDto;
import com.online.ecom.serviceinterface.MasterImageService;

@RestController
@RequestMapping("/api/master-images")
public class MasterImageController {

    private final MasterImageService service;

    public MasterImageController(MasterImageService service) {
        this.service = service;
    }
    
    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<MasterImageDto>> uploadImage(@RequestParam("file") MultipartFile file) {
        MasterImageDto dto = service.uploadImage(file);
        return ResponseEntity.ok(new ApiResponse<>(201, "SUCCESS", "Image uploaded successfully", dto));
    }

    @PostMapping(value = "/upload-multiple", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponse<List<MasterImageDto>>> uploadImages(@RequestParam("files") List<MultipartFile> files) {
        List<MasterImageDto> dtos = service.uploadImages(files);
        return ResponseEntity.ok(new ApiResponse<>(201, "SUCCESS", "Images uploaded successfully", dtos));
    }


    @GetMapping("/{imageId}/download")
    public ResponseEntity<byte[]> downloadImage(@PathVariable UUID imageId) {
        byte[] data = service.downloadImage(imageId);
        return ResponseEntity.ok()
                .contentType(MediaType.IMAGE_JPEG) // detect dynamically if needed
                .body(data);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<MasterImageDto>>> getAllImages() {
        List<MasterImageDto> images = service.getAllImages();
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "Images fetched successfully", images));
    }
}
