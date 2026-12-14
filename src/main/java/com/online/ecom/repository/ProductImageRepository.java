package com.online.ecom.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.online.ecom.model.ProductImage;

@Repository
public interface ProductImageRepository extends JpaRepository<ProductImage, UUID> {
    List<ProductImage> findByProductId(UUID productId);
    List<ProductImage> findBySkuId(UUID skuId); 
//    void deleteBySkuId(UUID skuId);

    @Modifying
    @Query("DELETE FROM ProductImage pi WHERE pi.skuId = :skuId")
    void deleteBySkuId(@Param("skuId") UUID skuId);
    
    
}
