package com.online.ecom.controller;

import com.online.ecom.dto.ApiResponse;
import com.online.ecom.dto.HomePageSectionDto;
import com.online.ecom.serviceinterface.IHomePageSectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/homepage-sections")
public class HomePageSectionController {

    @Autowired
    private IHomePageSectionService homePageSectionService;

    @PostMapping
    public ApiResponse<HomePageSectionDto> create(@RequestBody HomePageSectionDto dto) {
        return new ApiResponse<>(200, "SUCCESS", "Section created successfully",
                homePageSectionService.createSection(dto));
    }

    @PutMapping("/{id}")
    public ApiResponse<HomePageSectionDto> update(@PathVariable UUID id, @RequestBody HomePageSectionDto dto) {
        return new ApiResponse<>(200, "SUCCESS", "Section updated successfully",
                homePageSectionService.updateSection(id, dto));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable UUID id) {
        homePageSectionService.deleteSection(id);
        return new ApiResponse<>(200, "SUCCESS", "Section deleted successfully", null);
    }

    @GetMapping("/{id}")
    public ApiResponse<HomePageSectionDto> getById(@PathVariable UUID id) {
        return new ApiResponse<>(200, "SUCCESS", "Section fetched successfully",
                homePageSectionService.getSectionById(id));
    }

    @GetMapping
    public ApiResponse<List<HomePageSectionDto>> getAll(@RequestParam(required = false) UUID sectionId) {
        List<HomePageSectionDto> sections = sectionId == null
                ? homePageSectionService.getAllSections()
                : homePageSectionService.getSectionsBySection(sectionId);
        return new ApiResponse<>(200, "SUCCESS", "Sections fetched successfully", sections);
    }
}
