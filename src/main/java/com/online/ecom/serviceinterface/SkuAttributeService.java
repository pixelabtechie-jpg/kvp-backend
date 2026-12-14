package com.online.ecom.serviceinterface;

import java.util.List;
import java.util.UUID;

import com.online.ecom.dto.SkuAttributeDto;

public interface SkuAttributeService {
//    SkuAttributeDto createSkuAttribute(UUID skuId, SkuAttributeDto dto);
    List<SkuAttributeDto> getSkuAttributes(UUID skuId);
    SkuAttributeDto updateSkuAttribute(UUID id, SkuAttributeDto dto);
    void deleteSkuAttribute(UUID id);
//	List<SkuAttributeDto> createSkuAttributes(UUID skuId, SkuAttributeDto dto);
	/**
	 * Create multiple attribute values for a SKU.
	 * Request body must contain "values": ["Black", "Blue", ...]
	 */
	List<SkuAttributeDto> createSkuAttributes(UUID skuId, List<SkuAttributeDto> dtos);
}
