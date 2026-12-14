package com.online.ecom.controller;

import java.util.List;
import java.util.UUID;

import org.apache.http.HttpStatus;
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
import com.online.ecom.dto.AttributeDto;
import com.online.ecom.serviceinterface.AttributeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/catalog/attributes")
@RequiredArgsConstructor
public class AttributeController {

    private final AttributeService attributeService;

    @PostMapping
    public ResponseEntity<ApiResponse<AttributeDto>> createAttribute(@RequestBody AttributeDto dto) {
        AttributeDto created = attributeService.createAttribute(dto);
        return ResponseEntity.status(HttpStatus.SC_CREATED)
                .body(new ApiResponse<>(201, "SUCCESS", "Attribute created successfully", created));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<AttributeDto>>> getAllAttributes() {
        List<AttributeDto> attrs = attributeService.getAllAttributes();
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "Attributes fetched successfully", attrs));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AttributeDto>> getAttributeById(@PathVariable UUID id) {
        AttributeDto attr = attributeService.getAttributeById(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "Attribute fetched successfully", attr));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<AttributeDto>> updateAttribute(@PathVariable UUID id, @RequestBody AttributeDto dto) {
        AttributeDto updated = attributeService.updateAttribute(id, dto);
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "Attribute updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteAttribute(@PathVariable UUID id) {
        attributeService.deleteAttribute(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "Attribute deleted successfully", null));
    }
}
