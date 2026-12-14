package com.online.ecom.service.impl;

import com.online.ecom.dto.SectionDto;
import com.online.ecom.model.Section;
import com.online.ecom.repository.SectionRepository;
import com.online.ecom.serviceinterface.ISectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class SectionServiceImpl implements ISectionService {

    @Autowired
    private SectionRepository sectionRepository;

    private SectionDto toDto(Section entity) {
        return new SectionDto(entity.getId(), entity.getName(), entity.getIsActive());
    }

    private Section toEntity(SectionDto dto) {
        Section section = new Section();
        section.setId(dto.getId());
        section.setName(dto.getName());
        section.setIsActive(dto.getIsActive());
        return section;
    }

    @Override
    public SectionDto createSection(SectionDto dto) {
        if (sectionRepository.existsByName(dto.getName())) {
            throw new IllegalArgumentException("Section already exists with name: " + dto.getName());
        }
        Section saved = sectionRepository.save(toEntity(dto));
        return toDto(saved);
    }

    @Override
    public SectionDto updateSection(UUID id, SectionDto dto) {
        Section section = sectionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Section not found"));
        section.setName(dto.getName());
        section.setIsActive(dto.getIsActive());
        return toDto(sectionRepository.save(section));
    }

    @Override
    public void deleteSection(UUID id) {
        if (!sectionRepository.existsById(id)) {
            throw new IllegalArgumentException("Section not found");
        }
        sectionRepository.deleteById(id);
    }

    @Override
    public SectionDto getSectionById(UUID id) {
        Section section = sectionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Section not found"));
        return toDto(section);
    }

    @Override
    public List<SectionDto> getAllSections() {
        return sectionRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }
}
