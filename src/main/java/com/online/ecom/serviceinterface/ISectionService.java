package com.online.ecom.serviceinterface;

import com.online.ecom.dto.SectionDto;

import java.util.List;
import java.util.UUID;

public interface ISectionService {
    SectionDto createSection(SectionDto dto);
    SectionDto updateSection(UUID id, SectionDto dto);
    void deleteSection(UUID id);
    SectionDto getSectionById(UUID id);
    List<SectionDto> getAllSections();
}
