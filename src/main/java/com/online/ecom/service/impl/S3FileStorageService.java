package com.online.ecom.service.impl;

import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.online.ecom.serviceinterface.FileStorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

@Service
public class S3FileStorageService implements FileStorageService {
    
    @Autowired
    private AmazonS3 amazonS3;
    
    @Value("${cloud.aws.s3.bucket}")
    private String bucketName;
    
    @Override
    public String uploadFile(MultipartFile file, String fileKey) throws IOException {
        try {
            // Generate unique filename to prevent overwriting
            String uniqueFileKey = generateUniqueFileKey(fileKey, file.getOriginalFilename());
            
            // Create metadata
            ObjectMetadata metadata = new ObjectMetadata();
            metadata.setContentLength(file.getSize());
            metadata.setContentType(file.getContentType());
            
            // ✅ REMOVE the .withCannedAcl() call - ACLs are disabled on new buckets
            // Just upload without ACL
            amazonS3.putObject(new PutObjectRequest(
                bucketName, 
                uniqueFileKey, 
                file.getInputStream(), 
                metadata
            ));
            
            // Return S3 URL
            return amazonS3.getUrl(bucketName, uniqueFileKey).toString();
            
        } catch (Exception e) {
            throw new IOException("Failed to upload file to S3: " + file.getOriginalFilename(), e);
        }
    }
    
    @Override
    public void deleteFile(String fileKey) {
        try {
            amazonS3.deleteObject(bucketName, fileKey);
        } catch (Exception e) {
            throw new RuntimeException("Failed to delete file from S3: " + fileKey, e);
        }
    }
    
    private String generateUniqueFileKey(String originalKey, String originalFileName) {
        String timestamp = String.valueOf(System.currentTimeMillis());
        String uuid = UUID.randomUUID().toString().substring(0, 8);
        
        String fileName = originalFileName != null ? originalFileName : "file";
        String extension = "";
        
        int dotIndex = fileName.lastIndexOf('.');
        if (dotIndex > 0) {
            extension = fileName.substring(dotIndex);
            fileName = fileName.substring(0, dotIndex);
        }
        
        // Generate unique filename
        return originalKey.replace(fileName + extension, fileName + "_" + uuid + "_" + timestamp + extension);
    }
    
    public String getFileUrl(String fileKey) {
        return amazonS3.getUrl(bucketName, fileKey).toString();
    }
}