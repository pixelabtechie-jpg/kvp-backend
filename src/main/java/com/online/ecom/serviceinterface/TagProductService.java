package com.online.ecom.serviceinterface;

import java.util.List;
import java.util.UUID;

import com.online.ecom.dto.TagProductDto;
import com.online.ecom.model.Product;
import com.online.ecom.model.Tag;
import com.online.ecom.model.TagProductMapping;

public interface TagProductService {
    void assignProductsToTag(TagProductDto dto);
    List<Product> getProductsByTag(UUID tagId);

    // new methods
    void deleteMappingById(UUID mappingId);
    void deleteMappingsByTagId(UUID tagId);
    void deleteMappingsByProductId(UUID productId);
    List<Tag> getTagsByProduct(UUID productId);
	List<TagProductMapping> getAllMappings();
	TagProductMapping createMapping(UUID tagId, UUID productId);
	TagProductMapping updateMapping(UUID mappingId, UUID newProductId);
}
