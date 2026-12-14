package com.online.ecom.serviceinterface;

import java.util.List;
import java.util.UUID;

import com.online.ecom.dto.ProductDto;

public interface ProductService {
	ProductDto createProduct(ProductDto productDto);

	List<ProductDto> getProductsByTenant(UUID tenantId);
}