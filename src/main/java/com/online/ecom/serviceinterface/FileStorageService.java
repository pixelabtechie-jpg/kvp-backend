package com.online.ecom.serviceinterface;

import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;

public interface FileStorageService {
    String uploadFile(MultipartFile file, String fileKey) throws IOException;
    void deleteFile(String fileKey);
}