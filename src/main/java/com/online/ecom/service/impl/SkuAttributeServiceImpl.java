package com.online.ecom.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.online.ecom.dto.SkuAttributeDto;
import com.online.ecom.model.Attribute;
import com.online.ecom.model.Sku;
import com.online.ecom.model.SkuAttribute;
import com.online.ecom.repository.AttributeRepository;
import com.online.ecom.repository.SkuAttributeRepository;
import com.online.ecom.repository.SkuRepository;
import com.online.ecom.serviceinterface.SkuAttributeService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class SkuAttributeServiceImpl implements SkuAttributeService {

    private final SkuAttributeRepository skuAttrRepo;
    private final SkuRepository skuRepo;
    private final AttributeRepository attributeRepo;

    public SkuAttributeServiceImpl(SkuAttributeRepository skuAttrRepo,
                                   SkuRepository skuRepo,
                                   AttributeRepository attributeRepo) {
        this.skuAttrRepo = skuAttrRepo;
        this.skuRepo = skuRepo;
        this.attributeRepo = attributeRepo;
    }

    /**
     * Create multiple attribute values for a SKU.
     * Request body must contain "values": ["Black", "Blue", ...]
     */
    @Override
    public List<SkuAttributeDto> createSkuAttributes(UUID skuId, List<SkuAttributeDto> dtos) {
        Sku sku = skuRepo.findById(skuId).orElseThrow();

        List<SkuAttribute> saved = dtos.stream()
            .flatMap(dto -> {
                Attribute attribute = attributeRepo.findById(dto.getAttributeId()).orElseThrow();
                return dto.getValues().stream().map(val -> {
                    SkuAttribute attr = new SkuAttribute();
                    attr.setSku(sku);
                    attr.setAttribute(attribute);
                    attr.setValue(val);
                    return skuAttrRepo.save(attr);
                });
            })
            .collect(Collectors.toList());

        return saved.stream()
            .map(a -> new SkuAttributeDto(
                a.getId(),
                a.getAttribute().getId(),
                a.getAttribute().getName(),
                a.getSku().getId(),
                List.of(a.getValue())
            ))
            .collect(Collectors.toList());
    }


    @Override
    public List<SkuAttributeDto> getSkuAttributes(UUID skuId) {
        return skuAttrRepo.findBySkuId(skuId).stream()
                .map(a -> new SkuAttributeDto(
                    a.getId(),
                    a.getAttribute().getId(),
                    a.getAttribute().getName(),
                    a.getSku().getId(),
                    List.of(a.getValue())
                ))
                .collect(Collectors.toList());
    }

    @Override
    public SkuAttributeDto updateSkuAttribute(UUID id, SkuAttributeDto dto) {
        SkuAttribute attr = skuAttrRepo.findById(id).orElseThrow();

        // For update, we only take the first element from values[]
        if (dto.getValues() != null && !dto.getValues().isEmpty()) {
            attr.setValue(dto.getValues().get(0));
        }

        SkuAttribute updated = skuAttrRepo.save(attr);

        return new SkuAttributeDto(
            updated.getId(),
            updated.getAttribute().getId(),
            updated.getAttribute().getName(),
            updated.getSku().getId(),
            List.of(updated.getValue())
        );
    }

    @Override
    public void deleteSkuAttribute(UUID id) {
        skuAttrRepo.deleteById(id);
    }
}
