package com.online.ecom.service.impl;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.S3Object;
import com.online.ecom.dto.MasterImageDto;
import com.online.ecom.model.MasterImage;
import com.online.ecom.repository.MasterImageRepository;
import com.online.ecom.serviceinterface.MasterImageService;
import org.springframework.beans.factory.annotation.Value;

@Service
public class MasterImageServiceImpl implements MasterImageService {

    private final MasterImageRepository repo;
    private final AmazonS3 s3Client;

//    @Value("${aws.s3.bucket}")
//    private String bucketName;

    @Value("${cloud.aws.s3.bucket}")
    private String bucketName;

    public MasterImageServiceImpl(MasterImageRepository repo, AmazonS3 s3Client) {
        this.repo = repo;
        this.s3Client = s3Client;
    }

    @Override
    public MasterImageDto uploadImage(MultipartFile file) {
        String key = "master/" + UUID.randomUUID() + "-" + file.getOriginalFilename();

        try {
            ObjectMetadata metadata = new ObjectMetadata();
            metadata.setContentLength(file.getSize());
            s3Client.putObject(bucketName, key, file.getInputStream(), metadata);
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload image", e);
        }

        MasterImage entity = new MasterImage();
        entity.setFileName(file.getOriginalFilename());
        entity.setS3Key(key);
        entity.setUrl(s3Client.getUrl(bucketName, key).toString());

        MasterImage saved = repo.save(entity);
        return toDto(saved);
    }

    @Override
    public List<MasterImageDto> uploadImages(List<MultipartFile> files) {
        return files.stream()
                .map(this::uploadImage)
                .collect(Collectors.toList());
    }

    @Override
    public byte[] downloadImage(UUID imageId) {
        MasterImage image = repo.findById(imageId)
                .orElseThrow(() -> new IllegalArgumentException("Image not found"));

        S3Object s3Object = s3Client.getObject(bucketName, image.getS3Key());
        try (InputStream is = s3Object.getObjectContent()) {
            return is.readAllBytes();
        } catch (IOException e) {
            throw new RuntimeException("Failed to download image", e);
        }
    }

    @Override
    public List<MasterImageDto> getAllImages() {
        return repo.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private MasterImageDto toDto(MasterImage entity) {
        MasterImageDto dto = new MasterImageDto();
        dto.setId(entity.getId());
        dto.setFileName(entity.getFileName());
        dto.setS3Key(entity.getS3Key());
        dto.setUrl(entity.getUrl());
        return dto;
    }
}
