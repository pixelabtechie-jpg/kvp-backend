package com.online.ecom.controller;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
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

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.online.ecom.dto.ApiResponse;
import com.online.ecom.dto.SkuAttributeDto;
import com.online.ecom.serviceinterface.SkuAttributeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/catalog/skus/{skuId}/attributes")
@RequiredArgsConstructor
public class SkuAttributeController {

    private final SkuAttributeService skuAttributeService;

//    @PostMapping
//    public ResponseEntity<ApiResponse<List<SkuAttributeDto>>> createSkuAttribute(
//            @PathVariable UUID skuId,
//            @RequestBody List<SkuAttributeDto> dto) {
//        List<SkuAttributeDto> created = skuAttributeService.createSkuAttributes(skuId, dto);
//        return ResponseEntity.status(HttpStatus.SC_CREATED)
//                .body(new ApiResponse<>(200, "SUCCESS", "SKU Attributes created successfully", created));
//    }


    @PostMapping
    public ResponseEntity<ApiResponse<List<SkuAttributeDto>>> createSkuAttribute(
            @PathVariable UUID skuId,
            @RequestBody Object request) {
        
        List<SkuAttributeDto> dtoList;
        ObjectMapper mapper = new ObjectMapper();
        
        try {
            if (request instanceof List) {
                // Safely convert List<?> to List<SkuAttributeDto>
                dtoList = mapper.convertValue(request, new TypeReference<List<SkuAttributeDto>>() {});
            } else if (request instanceof Map) {
                // Convert single object to SkuAttributeDto and wrap in list
                SkuAttributeDto singleDto = mapper.convertValue(request, SkuAttributeDto.class);
                dtoList = Collections.singletonList(singleDto);
            } else {
                return ResponseEntity.badRequest()
                    .body(new ApiResponse<>(400, "ERROR", "Invalid request format. Expected object or array", null));
            }
            
            List<SkuAttributeDto> created = skuAttributeService.createSkuAttributes(skuId, dtoList);
            return ResponseEntity.status(HttpStatus.SC_CREATED)
                    .body(new ApiResponse<>(200, "SUCCESS", "SKU Attributes created successfully", created));
                    
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest()
                .body(new ApiResponse<>(400, "ERROR", "Failed to parse request: " + e.getMessage(), null));
        }
    }
    
    
    @GetMapping
    public ResponseEntity<ApiResponse<List<SkuAttributeDto>>> getSkuAttributes(@PathVariable UUID skuId) {
        List<SkuAttributeDto> attrs = skuAttributeService.getSkuAttributes(skuId);
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "SKU Attributes fetched successfully", attrs));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<SkuAttributeDto>> updateSkuAttribute(@PathVariable UUID skuId, @PathVariable UUID id, @RequestBody SkuAttributeDto dto) {
        SkuAttributeDto updated = skuAttributeService.updateSkuAttribute(id, dto);
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "SKU Attribute updated successfully", updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteSkuAttribute(@PathVariable UUID skuId, @PathVariable UUID id) {
        skuAttributeService.deleteSkuAttribute(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "SKU Attribute deleted successfully", null));
    }
}
