package com.online.ecom.service.impl;

import com.online.ecom.dto.AttributeValueDto;
import com.online.ecom.model.Attribute;
import com.online.ecom.model.AttributeValue;
import com.online.ecom.repository.AttributeRepository;
import com.online.ecom.repository.AttributeValueRepository;
import com.online.ecom.serviceinterface.AttributeValueService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AttributeValueServiceImpl implements AttributeValueService {

    private final AttributeValueRepository attributeValueRepo;
    private final AttributeRepository attributeRepo;

    @Override
    public AttributeValueDto create(AttributeValueDto dto) {
        Attribute attribute = attributeRepo.findById(dto.getAttributeId())
                .orElseThrow(() -> new RuntimeException("Attribute not found"));

        AttributeValue av = new AttributeValue();
        		av.setAttribute(attribute); 
        		av.setValue(dto.getValue());

        AttributeValue saved = attributeValueRepo.save(av);
        return toDto(saved);
    }

    @Override
    public AttributeValueDto update(UUID id, AttributeValueDto dto) {
        AttributeValue existing = attributeValueRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("AttributeValue not found"));

        if (dto.getValue() != null) existing.setValue(dto.getValue());
        AttributeValue updated = attributeValueRepo.save(existing);
        return toDto(updated);
    }

    @Override
    public void delete(UUID id) {
        attributeValueRepo.deleteById(id);
    }

    @Override
    public AttributeValueDto getById(UUID id) {
        return attributeValueRepo.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new RuntimeException("AttributeValue not found"));
    }

    @Override
    public List<AttributeValueDto> getByAttribute(UUID attributeId) {
        return attributeValueRepo.findByAttributeId(attributeId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private AttributeValueDto toDto(AttributeValue av) {
        return AttributeValueDto.builder()
                .id(av.getId())
                .attributeId(av.getAttribute().getId())
                .attributeName(av.getAttribute().getName())
                .value(av.getValue())
                .build();
    }
}
