package com.online.ecom.service.impl;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.S3Object;
import com.online.ecom.dto.ProductImageDto;
import com.online.ecom.model.ProductImage;
import com.online.ecom.repository.ProductImageRepository;
import com.online.ecom.serviceinterface.ProductImageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ProductImageServiceImpl implements ProductImageService {

    private final AmazonS3 s3Client;
    private final ProductImageRepository repo;

    @Value("${cloud.aws.s3.bucket}")
    private String bucketName;

    public ProductImageServiceImpl(AmazonS3 s3Client, ProductImageRepository repo) {
        this.s3Client = s3Client;
        this.repo = repo;
    }

    // Internal helper for single upload
    private ProductImageDto uploadInternal(UUID productId, UUID skuId, MultipartFile file) {
        try {
            String keyPrefix = (skuId != null) ? "skus/" + skuId : "products/" + productId;
            String key = keyPrefix + "/" + file.getOriginalFilename();

            ObjectMetadata metadata = new ObjectMetadata();
            metadata.setContentLength(file.getSize());
            s3Client.putObject(bucketName, key, file.getInputStream(), metadata);

            ProductImage entity = new ProductImage();
            entity.setProductId(productId);
            entity.setSkuId(skuId);
            entity.setFileName(file.getOriginalFilename());
            entity.setS3Key(key);
            entity.setUrl(s3Client.getUrl(bucketName, key).toString());

            ProductImage saved = repo.save(entity);
            return toDto(saved);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload image", e);
        }
    }

    // 👉 Product-level single image
    @Override
    public ProductImageDto uploadImage(UUID productId, MultipartFile file) {
        return uploadInternal(productId, null, file);
    }

    // 👉 SKU-level single image
    @Override
    public ProductImageDto uploadImage(UUID productId, UUID skuId, MultipartFile file) {
        return uploadInternal(productId, skuId, file);
    }

    // 👉 Product-level multiple images
    @Override
    public List<ProductImageDto> uploadImages(UUID productId, List<MultipartFile> files) {
        return files.stream()
                .map(file -> uploadInternal(productId, null, file))
                .collect(Collectors.toList());
    }

    // 👉 SKU-level multiple images
    @Override
    public List<ProductImageDto> uploadImages(UUID productId, UUID skuId, List<MultipartFile> files) {
        return files.stream()
                .map(file -> uploadInternal(productId, skuId, file))
                .collect(Collectors.toList());
    }

    @Override
    public byte[] downloadImage(UUID imageId) {
        ProductImage image = repo.findById(imageId)
                .orElseThrow(() -> new RuntimeException("Image not found"));

        S3Object s3Object = s3Client.getObject(bucketName, image.getS3Key());
        try {
            return s3Object.getObjectContent().readAllBytes();
        } catch (IOException e) {
            throw new RuntimeException("Failed to download image", e);
        }
    }

    @Override
    public List<ProductImageDto> getImagesByProduct(UUID productId) {
        return repo.findByProductId(productId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<ProductImageDto> getImagesBySku(UUID skuId) {
        return repo.findBySkuId(skuId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private ProductImageDto toDto(ProductImage entity) {
        return new ProductImageDto(
                entity.getId(),
                entity.getProductId(),
                entity.getSkuId(),
                entity.getFileName(),
                entity.getUrl()
        );
    }
}
