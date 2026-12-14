package com.online.ecom.serviceinterface;

import com.online.ecom.dto.BannerDto;

import java.util.List;
import java.util.UUID;

public interface IBannerService {
    BannerDto createBanner(BannerDto dto);
    BannerDto updateBanner(UUID id, BannerDto dto);
    void deleteBanner(UUID id);
    BannerDto getBannerById(UUID id);
    List<BannerDto> getAllBanners();
}
