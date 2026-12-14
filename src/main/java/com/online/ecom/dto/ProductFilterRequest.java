package com.online.ecom.dto;

import java.util.List;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductFilterRequest {
	private UUID categoryId;
	private UUID subCategoryId;
	private UUID brandId;
	private List<AttributeFilterDto> filters;
}