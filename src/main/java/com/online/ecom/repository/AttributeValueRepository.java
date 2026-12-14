package com.online.ecom.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.online.ecom.model.AttributeValue;

@Repository
public interface AttributeValueRepository extends JpaRepository<AttributeValue, UUID> {
    List<AttributeValue> findByAttributeId(UUID attributeId);
    Optional<AttributeValue> findByAttributeIdAndValue(UUID attributeId, String value); // ✅ add this
}
