package com.online.ecom.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.online.ecom.dto.ApiResponse;
import com.online.ecom.dto.TagDto;
import com.online.ecom.serviceinterface.TagService;

@RestController
@RequestMapping("/api/tags")
public class TagController {

    private final TagService service;

    public TagController(TagService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TagDto>> create(@RequestBody TagDto dto) {
        TagDto saved = service.createTag(dto);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Tag created successfully", saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TagDto>> update(@PathVariable UUID id, @RequestBody TagDto dto) {
        TagDto updated = service.updateTag(id, dto);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Tag updated successfully", updated));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TagDto>> getById(@PathVariable UUID id) {
        TagDto dto = service.getTag(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Tag fetched successfully", dto));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<TagDto>>> getAll() {
        List<TagDto> tags = service.getAllTags();
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Tags fetched successfully", tags));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        service.deleteTag(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "success", "Tag deleted successfully", null));
    }
}
