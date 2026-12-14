package com.online.ecom.repository;

import java.util.Collection;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.online.ecom.model.TagProductMapping;

@Repository
public interface TagProductRepository extends JpaRepository<TagProductMapping, UUID> {
    List<TagProductMapping> findByTagId(UUID tagId);
	void deleteByTagId(UUID tagId); 
	void deleteByProductId(UUID productId);
//	Collection<UUID> findByProductId(UUID productId);
	List<TagProductMapping> findByProductId(UUID productId);
}

