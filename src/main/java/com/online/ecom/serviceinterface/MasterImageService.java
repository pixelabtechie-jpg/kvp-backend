package com.online.ecom.serviceinterface;

import java.util.List;
import java.util.UUID;

import org.springframework.web.multipart.MultipartFile;

import com.online.ecom.dto.MasterImageDto;

public interface MasterImageService {
    MasterImageDto uploadImage(MultipartFile file);
    List<MasterImageDto> uploadImages(List<MultipartFile> files);
    byte[] downloadImage(UUID imageId);
    List<MasterImageDto> getAllImages();
}
