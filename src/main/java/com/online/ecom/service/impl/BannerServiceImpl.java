package com.online.ecom.service.impl;

import com.online.ecom.dto.BannerDto;
import com.online.ecom.model.Banner;
import com.online.ecom.repository.BannerRepository;
import com.online.ecom.serviceinterface.IBannerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
@Service
public class BannerServiceImpl implements IBannerService {

    @Autowired
    private BannerRepository bannerRepository;

    private BannerDto toDto(Banner entity) {
        return BannerDto.builder()
                .id(entity.getId())
                .title(entity.getTitle())
                .description(entity.getDescription())
                .imageUrls(entity.getImageUrls())
                .isActive(entity.getIsActive())
                .build();
    }

    private Banner toEntity(BannerDto dto) {
        Banner banner = new Banner();
        banner.setId(dto.getId());
        banner.setTitle(dto.getTitle());
        banner.setDescription(dto.getDescription());
        banner.setImageUrls(dto.getImageUrls());
        banner.setIsActive(dto.getIsActive());
        return banner;
    }

    @Override
    public BannerDto createBanner(BannerDto dto) {
        Banner saved = bannerRepository.save(toEntity(dto));
        return toDto(saved);
    }

    @Override
    public BannerDto updateBanner(UUID id, BannerDto dto) {
        Banner banner = bannerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Banner not found"));
        banner.setTitle(dto.getTitle());
        banner.setDescription(dto.getDescription());
        banner.setImageUrls(dto.getImageUrls());
        banner.setIsActive(dto.getIsActive());
        return toDto(bannerRepository.save(banner));
    }

    @Override
    public void deleteBanner(UUID id) {
        if (!bannerRepository.existsById(id)) {
            throw new IllegalArgumentException("Banner not found");
        }
        bannerRepository.deleteById(id);
    }

    @Override
    public BannerDto getBannerById(UUID id) {
        return bannerRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Banner not found"));
    }

    @Override
    public List<BannerDto> getAllBanners() {
        return bannerRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}
