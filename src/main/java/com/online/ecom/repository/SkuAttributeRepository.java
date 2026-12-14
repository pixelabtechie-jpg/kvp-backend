package com.online.ecom.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.online.ecom.model.SkuAttribute;

@Repository
public interface SkuAttributeRepository extends JpaRepository<SkuAttribute, UUID> {

    //  Find all attributes linked to a given SKU
    List<SkuAttribute> findBySkuId(UUID skuId);

    //  Find all SKU attributes for a given attribute definition (e.g., all SKUs with "Color")
    List<SkuAttribute> findByAttributeId(UUID attributeId);

    //  Optional: check if a SKU already has a specific attribute value
    boolean existsBySkuIdAndAttributeIdAndValue(UUID skuId, UUID attributeId, String value);
    
    @Modifying
    @Query("DELETE FROM SkuAttribute sa WHERE sa.sku.id = :skuId")
    void deleteBySkuId(@Param("skuId") UUID skuId);
}
