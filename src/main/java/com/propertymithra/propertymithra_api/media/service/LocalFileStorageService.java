package com.propertymithra.propertymithra_api.media.service;

import com.propertymithra.propertymithra_api.common.enums.UploadCategory;
import com.propertymithra.propertymithra_api.common.exception.BadRequestException;
import com.propertymithra.propertymithra_api.media.dto.response.FileUploadResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.OffsetDateTime;
import java.util.UUID;

@Service
@Primary
public class LocalFileStorageService implements FileStorageService {

    @Value("${app.file-upload.base-dir}")
    private String baseDir;

    @Value("${app.file-upload.base-url}")
    private String baseUrl;

    @Override
    public FileUploadResponse uploadFile(MultipartFile file, UploadCategory category) {
        validateFile(file);

        try {
            String originalFileName = StringUtils.cleanPath(file.getOriginalFilename());
            String extension = extractExtension(originalFileName);
            String generatedFileName = UUID.randomUUID() + (extension.isBlank() ? "" : "." + extension);

            String folderName = resolveFolder(category);
            String dateFolder = OffsetDateTime.now().toLocalDate().toString();

            Path uploadPath = Paths.get(baseDir, folderName, dateFolder);
            Files.createDirectories(uploadPath);

            Path targetPath = uploadPath.resolve(generatedFileName);
            Files.copy(file.getInputStream(), targetPath);

            String relativePath = folderName + "/" + dateFolder + "/" + generatedFileName;
            String fileUrl = baseUrl + "/" + relativePath.replace("\\", "/");

            FileUploadResponse response = new FileUploadResponse();
            response.setFileName(generatedFileName);
            response.setOriginalFileName(originalFileName);
            response.setContentType(file.getContentType());
            response.setSize(file.getSize());
            response.setStoragePath(targetPath.toString());
            response.setFileUrl(fileUrl);

            return response;
        } catch (IOException ex) {
            throw new BadRequestException("Failed to upload file");
        }
    }

    private void validateFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("File is required");
        }

        if (file.getSize() > 10 * 1024 * 1024) {
            throw new BadRequestException("File size must be less than 10 MB");
        }
    }

    private String resolveFolder(UploadCategory category) {
        return switch (category) {
            case PROPERTY -> "property";
            case AGENT_KYC -> "agent-kyc";
            case BLOG -> "blog";
            case GENERAL -> "general";
        };
    }

    private String extractExtension(String fileName) {
        if (fileName == null || !fileName.contains(".")) {
            return "";
        }
        return fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase();
    }
}
