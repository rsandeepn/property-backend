package com.propertymithra.propertymithra_api.media.controller;

import com.propertymithra.propertymithra_api.common.dto.ApiResponse;
import com.propertymithra.propertymithra_api.common.enums.UploadCategory;
import com.propertymithra.propertymithra_api.media.dto.response.FileUploadResponse;
import com.propertymithra.propertymithra_api.media.service.FileStorageService;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RequestMapping("/api")
@RestController
public class FileUploadController {

    private final FileStorageService fileStorageService;

    public FileUploadController(FileStorageService fileStorageService) {
        this.fileStorageService = fileStorageService;
    }

    @PostMapping("/agent/uploads")
    public ApiResponse<FileUploadResponse> uploadAgentFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("category") UploadCategory category
    ) {
        return ApiResponse.success(fileStorageService.uploadFile(file, category));
    }

    @PostMapping("/admin/uploads")
    public ApiResponse<FileUploadResponse> uploadAdminFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("category") UploadCategory category
    ) {
        return ApiResponse.success(fileStorageService.uploadFile(file, category));
    }
}
