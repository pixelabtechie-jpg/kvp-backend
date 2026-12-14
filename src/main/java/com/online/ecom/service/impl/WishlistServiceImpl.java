package com.online.ecom.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.online.ecom.dto.ProductDto;
import com.online.ecom.dto.SkuDto;
import com.online.ecom.dto.WishlistDTO;
import com.online.ecom.model.Product;
import com.online.ecom.model.Sku;
import com.online.ecom.model.Wishlist;
import com.online.ecom.repository.BrandRepository;
import com.online.ecom.repository.CategoryRepository;
import com.online.ecom.repository.ProductRepository;
import com.online.ecom.repository.SubCategoryRepository;
import com.online.ecom.repository.WishlistRepository;
import com.online.ecom.serviceinterface.CatalogService;
import com.online.ecom.serviceinterface.WishlistService;

@Service
public class WishlistServiceImpl implements WishlistService {

	private final WishlistRepository repository;
	private final ProductRepository productRepository;
	private final CategoryRepository categoryRepository;
	private final SubCategoryRepository subCategoryRepository;
	private final BrandRepository brandRepository;

	
	@Autowired
	private CatalogService catalogService;
	
	public WishlistServiceImpl(WishlistRepository wishlistRepository, ProductRepository productRepository,
			CategoryRepository categoryRepository, SubCategoryRepository subCategoryRepository,
			BrandRepository brandRepository) {
		this.repository = wishlistRepository;
		this.productRepository = productRepository;
		this.categoryRepository = categoryRepository;
		this.subCategoryRepository = subCategoryRepository;
		this.brandRepository = brandRepository;
	}

	private WishlistDTO toDTO(Wishlist entity) {
		WishlistDTO dto = new WishlistDTO();
		dto.setId(entity.getId());
		dto.setUserId(entity.getUserId());
		dto.setProductId(entity.getProductId());
		dto.setCreatedAt(entity.getCreatedAt());
		return dto;
	}

	private Wishlist toEntity(WishlistDTO dto) {
		Wishlist entity = new Wishlist();
		entity.setId(dto.getId());
		entity.setUserId(dto.getUserId());
		entity.setProductId(dto.getProductId());
		entity.setCreatedAt(dto.getCreatedAt() != null ? dto.getCreatedAt() : LocalDateTime.now());
		return entity;
	}

	@Override
	public WishlistDTO addToWishlist(WishlistDTO dto) {
		// Prevent duplicates
		repository.findByUserIdAndProductId(dto.getUserId(), dto.getProductId()).ifPresent(existing -> {
			throw new RuntimeException("Product already in wishlist");
		});

		Wishlist saved = repository.save(toEntity(dto));
		WishlistDTO response = toDTO(saved);

		// Enrich with product details
		productRepository.findById(saved.getProductId())
				.ifPresent(product -> response.setProductDto(toProductDTO(product)));

		return response;
	}

	@Override
	public void removeFromWishlist(UUID userId, UUID productId) {
		repository.findByUserIdAndProductId(userId, productId).ifPresent(repository::delete);
	}

	@Override
	public List<WishlistDTO> getWishlistByUser(UUID userId) {
	    List<Wishlist> wishlistItems = repository.findByUserId(userId);

	    return wishlistItems.stream().map(item -> {
	        WishlistDTO dto = new WishlistDTO();
	        dto.setId(item.getId());
	        dto.setUserId(item.getUserId());
	        dto.setProductId(item.getProductId());
	        dto.setCreatedAt(item.getCreatedAt());

	        Product product = productRepository.findById(item.getProductId())
	                .orElseThrow(() -> new RuntimeException("Product not found: " + item.getProductId()));

	        // Enrich product with SKUs
	        ProductDto productDto = toProductDTO(product);

	        dto.setProductDto(productDto);
	        return dto;
	    }).toList();
	}


	private ProductDto toProductDTO(Product product) {
	    ProductDto dto = new ProductDto();
	    dto.setId(product.getId());
	    dto.setCategoryId(product.getCategoryId());
	    dto.setSubCategoryId(product.getSubCategoryId());
	    dto.setBrandId(product.getBrandId());

	    // Resolve category, subcategory, brand names
	    categoryRepository.findById(product.getCategoryId())
	            .ifPresent(cat -> dto.setCategoryName(cat.getName()));
	    subCategoryRepository.findById(product.getSubCategoryId())
	            .ifPresent(sub -> dto.setSubCategoryName(sub.getName()));
	    brandRepository.findById(product.getBrandId())
	            .ifPresent(brand -> dto.setBrandName(brand.getName()));

	    dto.setProductTitle(product.getProductTitle());
	    dto.setDescription(product.getDescription());
	    dto.setIsPrice(product.getIsPrice());
	    dto.setWasPrice(product.getWasPrice());

	    // ✅ Use your existing method to fetch SKUs by productId
	    List<SkuDto> skuDtos = catalogService.getSkusByProduct(product.getId());
	    dto.setSkus(skuDtos);

	    dto.setColors(product.getColors());
	    dto.setAvailableStock(product.getAvailableStock());
	    dto.setImages(product.getImages());
	    dto.setMetaTitle(product.getMetaTitle());
	    dto.setMetaDesc(product.getMetaDesc());
	    dto.setStatus(product.getStatus());

	    return dto;
	}




}
