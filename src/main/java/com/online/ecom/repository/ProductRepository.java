package com.online.ecom.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.online.ecom.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {
	
	    // Single filters
	    List<Product> findBySubCategoryId(UUID subCategoryId);
	    List<Product> findByBrandId(UUID brandId);
	    List<Product> findBySubCategoryIdIn(List<UUID> subCategoryIds);

	    // Combined filters
	    List<Product> findByBrandIdAndSubCategoryId(UUID brandId, UUID subCategoryId);
	    List<Product> findByBrandIdAndSubCategoryIdIn(UUID brandId, List<UUID> subCategoryIds);
		List<Product> findByCategoryId(UUID categoryId);
	
}