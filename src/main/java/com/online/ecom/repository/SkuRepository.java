package com.online.ecom.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.online.ecom.model.Sku;

@Repository
public interface SkuRepository extends JpaRepository<Sku, UUID> {
    List<Sku> findByProductId(UUID productId);
    Optional<Sku> findBySkuCode(String skuCode);

}
