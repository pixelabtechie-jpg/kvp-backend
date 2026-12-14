package com.online.ecom.serviceinterface;

import com.online.ecom.dto.ProductImageDto;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

	public interface ProductImageService {
	    ProductImageDto uploadImage(UUID productId, MultipartFile file);
	    List<ProductImageDto> uploadImages(UUID productId, List<MultipartFile> files);
	    List<ProductImageDto> uploadImages(UUID productId, UUID skuId, List<MultipartFile> files);
	    byte[] downloadImage(UUID imageId);
	    List<ProductImageDto> getImagesByProduct(UUID productId);
		List<ProductImageDto> getImagesBySku(UUID skuId);
		ProductImageDto uploadImage(UUID productId, UUID skuId, MultipartFile file);
	}

