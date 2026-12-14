package com.online.ecom.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.online.ecom.dto.ApiResponse;
import com.online.ecom.dto.BannerDto;
import com.online.ecom.serviceinterface.IBannerService;

@RestController
@RequestMapping("/api/banners")
public class BannerController {

    @Autowired
    private IBannerService bannerService;

    @PostMapping
    public ApiResponse<BannerDto> createBanner(@RequestBody BannerDto dto) {
        BannerDto created = bannerService.createBanner(dto);
        return new ApiResponse<>(200, "SUCCESS", "Banner created successfully", created);
    }

    @PutMapping("/{id}")
    public ApiResponse<BannerDto> updateBanner(@PathVariable UUID id, @RequestBody BannerDto dto) {
        BannerDto updated = bannerService.updateBanner(id, dto);
        return new ApiResponse<>(200, "SUCCESS", "Banner updated successfully", updated);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteBanner(@PathVariable UUID id) {
        bannerService.deleteBanner(id);
        return new ApiResponse<>(200, "SUCCESS", "Banner deleted successfully", null);
    }

    @GetMapping("/{id}")
    public ApiResponse<BannerDto> getBannerById(@PathVariable UUID id) {
        BannerDto banner = bannerService.getBannerById(id);
        return new ApiResponse<>(200, "SUCCESS", "Banner fetched successfully", banner);
    }

    @GetMapping
    public ApiResponse<List<BannerDto>> getAllBanners() {
        return new ApiResponse<>(200, "SUCCESS", "Banners fetched successfully",
                bannerService.getAllBanners());
    }
}
