package com.online.ecom.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateSkuRequestDto {
    private String skuCode;
    private Double price;
    private String hexCode;
    private Integer stockQuantity;
    private List<SkuAttributeDto> attributes;
    private List<String> imageUrls;
//    private List<String> imageFileNames;
}