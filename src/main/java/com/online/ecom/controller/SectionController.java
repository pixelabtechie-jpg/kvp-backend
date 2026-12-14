package com.online.ecom.controller;

import com.online.ecom.dto.ApiResponse;
import com.online.ecom.dto.SectionDto;
import com.online.ecom.serviceinterface.ISectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/sections")
public class SectionController {

    @Autowired
    private ISectionService sectionService;

    @PostMapping
    public ApiResponse<SectionDto> createSection(@RequestBody SectionDto dto) {
        SectionDto created = sectionService.createSection(dto);
        return new ApiResponse<>(200, "SUCCESS", "Section created successfully", created);
    }

    @PutMapping("/{id}")
    public ApiResponse<SectionDto> updateSection(@PathVariable UUID id, @RequestBody SectionDto dto) {
        SectionDto updated = sectionService.updateSection(id, dto);
        return new ApiResponse<>(200, "SUCCESS", "Section updated successfully", updated);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteSection(@PathVariable UUID id) {
        sectionService.deleteSection(id);
        return new ApiResponse<>(200, "SUCCESS", "Section deleted successfully", null);
    }

    @GetMapping("/{id}")
    public ApiResponse<SectionDto> getSectionById(@PathVariable UUID id) {
        SectionDto section = sectionService.getSectionById(id);
        return new ApiResponse<>(200, "SUCCESS", "Section fetched successfully", section);
    }

    @GetMapping
    public ApiResponse<List<SectionDto>> getAllSections() {
        List<SectionDto> sections = sectionService.getAllSections();
        return new ApiResponse<>(200, "SUCCESS", "Sections fetched successfully", sections);
    }
}
