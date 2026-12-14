package com.online.ecom.service.impl;
//@Service
//public class S3Service {
//
//    private final AmazonS3 s3Client;
//
//    @Value("${cloud.aws.s3.bucket}")
//    private String bucketName;
//
//    public S3Service(AmazonS3 s3Client) {
//        this.s3Client = s3Client;
//    }
//
//    public String uploadFile(String folder, String fileName, MultipartFile file) {
//        try {
//            String key = folder + "/" + fileName;
//
//            ObjectMetadata metadata = new ObjectMetadata();
//            metadata.setContentLength(file.getSize());
//
//            s3Client.putObject(bucketName, key, file.getInputStream(), metadata);
//
//            return s3Client.getUrl(bucketName, key).toString();
//        } catch (IOException e) {
//            throw new RuntimeException("Failed to upload file", e);
//        }
//    }
//
//    public byte[] downloadFile(String key) {
//        try {
//            S3Object s3Object = s3Client.getObject(bucketName, key);
//            return s3Object.getObjectContent().readAllBytes();
//        } catch (IOException e) {
//            throw new RuntimeException("Failed to download file", e);
//        }
//    }
//}
