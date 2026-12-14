package com.online.ecom.serviceinterface;

import com.online.ecom.dto.HomePageSectionDto;

import java.util.List;
import java.util.UUID;

public interface IHomePageSectionService {
    HomePageSectionDto createSection(HomePageSectionDto dto);
    HomePageSectionDto updateSection(UUID id, HomePageSectionDto dto);
    void deleteSection(UUID id);
    HomePageSectionDto getSectionById(UUID id);
    List<HomePageSectionDto> getSectionsBySection(UUID sectionId);
    List<HomePageSectionDto> getAllSections();
}
