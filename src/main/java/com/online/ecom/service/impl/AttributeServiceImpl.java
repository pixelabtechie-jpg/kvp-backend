package com.online.ecom.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.online.ecom.dto.AttributeDto;
import com.online.ecom.model.Attribute;
import com.online.ecom.repository.AttributeRepository;
import com.online.ecom.serviceinterface.AttributeService;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class AttributeServiceImpl implements AttributeService {

    private final AttributeRepository attributeRepo;

    public AttributeServiceImpl(AttributeRepository attributeRepo) {
        this.attributeRepo = attributeRepo;
    }

    @Override
    public AttributeDto createAttribute(AttributeDto dto) {
        Attribute attr = new Attribute();
        attr.setName(dto.getName());
        attr.setDescription(dto.getDescription());
        Attribute saved = attributeRepo.save(attr);
        return new AttributeDto(saved.getId(), saved.getName(), saved.getDescription());
    }

    @Override
    public List<AttributeDto> getAllAttributes() {
        return attributeRepo.findAll().stream()
                .map(a -> new AttributeDto(a.getId(), a.getName(), a.getDescription()))
                .collect(Collectors.toList());
    }

    @Override
    public AttributeDto getAttributeById(UUID id) {
        Attribute attr = attributeRepo.findById(id).orElseThrow();
        return new AttributeDto(attr.getId(), attr.getName(), attr.getDescription());
    }

    @Override
    public AttributeDto updateAttribute(UUID id, AttributeDto dto) {
        Attribute attr = attributeRepo.findById(id).orElseThrow();
        attr.setName(dto.getName());
        attr.setDescription(dto.getDescription());
        Attribute updated = attributeRepo.save(attr);
        return new AttributeDto(updated.getId(), updated.getName(), updated.getDescription());
    }

    @Override
    public void deleteAttribute(UUID id) {
        attributeRepo.deleteById(id);
    }
}
