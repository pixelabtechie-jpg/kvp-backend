package com.online.ecom.service.impl;

import com.online.ecom.dto.HomePageSectionDto;
import com.online.ecom.dto.ProductDto;
import com.online.ecom.dto.SectionDto;
import com.online.ecom.exception.ResourceNotFoundException;
import com.online.ecom.model.HomePageSection;
import com.online.ecom.model.Section;
import com.online.ecom.repository.HomePageSectionRepository;
import com.online.ecom.repository.ProductRepository;
import com.online.ecom.repository.SectionRepository;
import com.online.ecom.serviceinterface.CatalogService;
import com.online.ecom.serviceinterface.IHomePageSectionService;
import com.online.ecom.serviceinterface.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class HomePageSectionServiceImpl implements IHomePageSectionService {

    @Autowired
    private HomePageSectionRepository homePageSectionRepository;

    @Autowired
    private SectionRepository sectionRepository;

    @Autowired
    private CatalogService productService; // must provide getProductById(UUID)
    
    @Autowired
    private ProductRepository productRepository;

    private HomePageSectionDto toDto(HomePageSection entity) {
        List<ProductDto> productDtos = entity.getProductIds().stream()
                .map(productService::getProductById)
                .collect(Collectors.toList());

        SectionDto sectionDto = new SectionDto(
                entity.getSection().getId(),
                entity.getSection().getName(),
                entity.getSection().getIsActive()
        );

        return new HomePageSectionDto(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                sectionDto,
                entity.getDisplayOrder(),
                entity.getIsActive(),
                entity.getProductIds(),
                productDtos
        );
    }

    private HomePageSection toEntity(HomePageSectionDto dto) {
        HomePageSection entity = new HomePageSection();
        entity.setId(dto.getId());
        entity.setTitle(dto.getTitle());
        entity.setDescription(dto.getDescription());
        entity.setProductIds(dto.getProductIds());

        Section section = sectionRepository.findById(dto.getSection().getId())
                .orElseThrow(() -> new IllegalArgumentException("Section not found"));
        entity.setSection(section);

        entity.setDisplayOrder(dto.getDisplayOrder());
        entity.setIsActive(dto.getIsActive());
        return entity;
    }

    @Override
    public HomePageSectionDto createSection(HomePageSectionDto dto) {
    	// Validate product exists FIRST - this is the key fix!
    	 List<UUID> productIds = dto.getProductIds(); // Assuming productIds is in the main DTO
    	    
    	    // OR if productIds is inside section object:
    	    // List<UUID> productIds = dto.getSection() != null ? dto.getSection().getProductIds() : null;
    	    
    	    // 2. Validate products exist BEFORE converting to entity
    	    if (productIds != null && !productIds.isEmpty()) {
    	        validateProductsExist(productIds);
    	    } else {
    	        throw new IllegalArgumentException("At least one product ID is required");
    	    }
        HomePageSection saved = homePageSectionRepository.save(toEntity(dto));
        return toDto(saved);
    }
        
        /**
         * Validate that all product IDs exist in the database
         */
        private void validateProductsExist(List<UUID> productIds) {
            for (UUID productId : productIds) {
                if (!productRepository.existsById(productId)) {
                    throw new ResourceNotFoundException("Product not found with id: " + productId);
                }
            }
        }

    @Override
    public HomePageSectionDto updateSection(UUID id, HomePageSectionDto dto) {
        HomePageSection entity = homePageSectionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("HomePageSection not found"));
        entity.setTitle(dto.getTitle());
        entity.setDescription(dto.getDescription());
        entity.setProductIds(dto.getProductIds());
        entity.setDisplayOrder(dto.getDisplayOrder());
        entity.setIsActive(dto.getIsActive());

        Section section = sectionRepository.findById(dto.getSection().getId())
                .orElseThrow(() -> new IllegalArgumentException("Section not found"));
        entity.setSection(section);

        return toDto(homePageSectionRepository.save(entity));
    }

    @Override
    public void deleteSection(UUID id) {
        if (!homePageSectionRepository.existsById(id)) {
            throw new IllegalArgumentException("HomePageSection not found");
        }
        homePageSectionRepository.deleteById(id);
    }

    @Override
    public HomePageSectionDto getSectionById(UUID id) {
        return toDto(homePageSectionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("HomePageSection not found")));
    }

    @Override
    public List<HomePageSectionDto> getSectionsBySection(UUID sectionId) {
        return homePageSectionRepository.findBySectionId(sectionId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<HomePageSectionDto> getAllSections() {
        return homePageSectionRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}
