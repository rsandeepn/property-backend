package com.propertymithra.propertymithra_api.media.service;

import com.propertymithra.propertymithra_api.common.enums.UploadCategory;
import com.propertymithra.propertymithra_api.media.dto.response.FileUploadResponse;
import org.springframework.web.multipart.MultipartFile;

public interface FileStorageService {

    FileUploadResponse uploadFile(MultipartFile file, UploadCategory category);
}
