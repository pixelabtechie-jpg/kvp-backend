package com.online.ecom.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.online.ecom.dto.TagProductDto;
import com.online.ecom.model.Product;
import com.online.ecom.model.Tag;
import com.online.ecom.model.TagProductMapping;
import com.online.ecom.repository.ProductRepository;
import com.online.ecom.repository.TagProductRepository;
import com.online.ecom.repository.TagRepository;
import com.online.ecom.serviceinterface.TagProductService;

import jakarta.transaction.Transactional;
@Service
public class TagProductServiceImpl implements TagProductService {

    private final TagProductRepository tagProductRepo;
    private final ProductRepository productRepo;
    private final TagRepository tagRepo;

    public TagProductServiceImpl(TagProductRepository tagProductRepo,
                                 ProductRepository productRepo,
                                 TagRepository tagRepo) {
        this.tagProductRepo = tagProductRepo;
        this.productRepo = productRepo;
        this.tagRepo = tagRepo;
    }

    @Override
    @Transactional
    public void assignProductsToTag(TagProductDto dto) {
        // clear old mappings
        tagProductRepo.deleteByTagId(dto.getTagId());

        // save new mappings
        dto.getProductIds().forEach(productId -> {
            TagProductMapping mapping = new TagProductMapping();
            mapping.setTagId(dto.getTagId());
            mapping.setProductId(productId);
            tagProductRepo.save(mapping);
        });
    }

    @Override
    public List<Product> getProductsByTag(UUID tagId) {
        return tagProductRepo.findByTagId(tagId).stream()
                .map(m -> productRepo.findById(m.getProductId())
                        .orElseThrow(() -> new RuntimeException("Product not found")))
                .collect(Collectors.toList());
    }

    @Override
    public List<Tag> getTagsByProduct(UUID productId) {
        List<TagProductMapping> mappings = tagProductRepo.findByProductId(productId);
        return mappings.stream()
                .map(m -> tagRepo.findById(m.getTagId())
                        .orElseThrow(() -> new RuntimeException("Tag not found")))
                .collect(Collectors.toList());
    }

    // Delete by mapping ID
    @Override
    public void deleteMappingById(UUID mappingId) {
        tagProductRepo.deleteById(mappingId);
    }

    // Delete all mappings for a tag
    @Override
    public void deleteMappingsByTagId(UUID tagId) {
        tagProductRepo.deleteByTagId(tagId);
    }

    // Delete all mappings for a product
    @Override
    public void deleteMappingsByProductId(UUID productId) {
        tagProductRepo.deleteByProductId(productId);
    }

    // ✅ New: Get all mappings
    @Override
    public List<TagProductMapping> getAllMappings() {
        return tagProductRepo.findAll();
    }

    // ✅ New: Create single mapping (without clearing old ones)
    @Override
    @Transactional
    public TagProductMapping createMapping(UUID tagId, UUID productId) {
        TagProductMapping mapping = new TagProductMapping();
        mapping.setTagId(tagId);
        mapping.setProductId(productId);
        return tagProductRepo.save(mapping);
    }

    // ✅ New: Update mapping (change product for a tag)
    @Override
    @Transactional
    public TagProductMapping updateMapping(UUID mappingId, UUID newProductId) {
        TagProductMapping mapping = tagProductRepo.findById(mappingId)
                .orElseThrow(() -> new RuntimeException("Mapping not found"));
        mapping.setProductId(newProductId);
        return tagProductRepo.save(mapping);
    }
}
