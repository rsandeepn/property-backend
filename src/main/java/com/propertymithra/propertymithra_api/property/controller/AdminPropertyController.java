package com.propertymithra.propertymithra_api.property.controller;

import com.propertymithra.propertymithra_api.common.dto.ApiResponse;
import com.propertymithra.propertymithra_api.property.dto.request.PropertyApprovalRequest;
import com.propertymithra.propertymithra_api.property.dto.request.PropertyStatusUpdateRequest;
import com.propertymithra.propertymithra_api.property.dto.request.PropertyVerificationUpdateRequest;
import com.propertymithra.propertymithra_api.property.dto.response.PropertyAdminResponse;
import com.propertymithra.propertymithra_api.property.service.PropertyService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/admin/properties")
@RestController
public class AdminPropertyController {

    private final PropertyService propertyService;

    public AdminPropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @GetMapping("/pending")
    public ApiResponse<List<PropertyAdminResponse>> getPendingProperties() {
        return ApiResponse.success(propertyService.getPendingProperties());
    }

    @PostMapping("/{propertyId}/review")
    public ApiResponse<PropertyAdminResponse> reviewProperty(
            @PathVariable Long propertyId,
            @Valid @RequestBody PropertyApprovalRequest request
    ) {
        Long adminId = 1L;
        return ApiResponse.success(propertyService.reviewProperty(propertyId, request, adminId));
    }

    @PostMapping("/{propertyId}/verification")
    public ApiResponse<PropertyAdminResponse> updateVerificationStage(
            @PathVariable Long propertyId,
            @Valid @RequestBody PropertyVerificationUpdateRequest request
    ) {
        Long adminId = 1L;
        return ApiResponse.success(propertyService.updateVerificationStage(propertyId, request, adminId));
    }

    @PostMapping("/{propertyId}/status")
    public ApiResponse<PropertyAdminResponse> updatePropertyStatus(
            @PathVariable Long propertyId,
            @Valid @RequestBody PropertyStatusUpdateRequest request
    ) {
        Long adminId = 1L;
        return ApiResponse.success(propertyService.updatePropertyStatus(propertyId, request, adminId));
    }
}
