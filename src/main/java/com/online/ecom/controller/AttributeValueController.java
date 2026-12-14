package com.online.ecom.controller;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.online.ecom.dto.ApiResponse;
import com.online.ecom.dto.AttributeValueDto;
import com.online.ecom.serviceinterface.AttributeValueService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/attribute-values")
@RequiredArgsConstructor
public class AttributeValueController {

    private final AttributeValueService attributeValueService;

    @PostMapping
    public ResponseEntity<ApiResponse<AttributeValueDto>> create(@RequestBody AttributeValueDto dto) {
        AttributeValueDto created = attributeValueService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>(201, "SUCCESS", "Attribute value created successfully", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AttributeValueDto>> update(@PathVariable UUID id, @RequestBody AttributeValueDto dto) {
        AttributeValueDto updated = attributeValueService.update(id, dto);
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "Attribute value updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable UUID id) {
        attributeValueService.delete(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "Attribute value deleted successfully", null));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AttributeValueDto>> getById(@PathVariable UUID id) {
        AttributeValueDto dto = attributeValueService.getById(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "Attribute value fetched successfully", dto));
    }

    @GetMapping("/attribute/{attributeId}")
    public ResponseEntity<ApiResponse<List<AttributeValueDto>>> getByAttribute(@PathVariable UUID attributeId) {
        List<AttributeValueDto> values = attributeValueService.getByAttribute(attributeId);
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "Attribute values fetched successfully", values));
    }
    
    @GetMapping("/filter/multi")
    public ResponseEntity<ApiResponse<Map<UUID, List<AttributeValueDto>>>> filterByAttributes(
            @RequestParam List<UUID> attributeIds) {
        Map<UUID, List<AttributeValueDto>> result = attributeIds.stream()
            .collect(Collectors.toMap(
                id -> id,
                id -> attributeValueService.getByAttribute(id)
            ));

        return ResponseEntity.ok(
            new ApiResponse<>(200, "SUCCESS", "Attribute values fetched successfully", result)
        );
    }

    @GetMapping("/filter")
    public ResponseEntity<ApiResponse<List<AttributeValueDto>>> filterByAttribute(
            @RequestParam UUID attributeId) {
        List<AttributeValueDto> values = attributeValueService.getByAttribute(attributeId);
        return ResponseEntity.ok(
            new ApiResponse<>(200, "SUCCESS", "Attribute values fetched successfully", values)
        );
    }

}
