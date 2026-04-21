package com.propertymithra.propertymithra_api.property.controller;

import com.propertymithra.propertymithra_api.common.dto.ApiResponse;
import com.propertymithra.propertymithra_api.property.dto.request.PropertyCreateRequest;
import com.propertymithra.propertymithra_api.property.dto.request.PropertyMediaCreateRequest;
import com.propertymithra.propertymithra_api.property.dto.request.PropertyMediaUpdateRequest;
import com.propertymithra.propertymithra_api.property.dto.response.PropertyMediaResponse;
import com.propertymithra.propertymithra_api.property.service.PropertyService;
import com.propertymithra.propertymithra_api.property.entity.Property;
import com.propertymithra.propertymithra_api.security.SecurityUtils;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RequestMapping("/api/agent/properties")
@RestController
public class AgentPropertyController {

    private final PropertyService propertyService;

    public AgentPropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @PostMapping
    public ApiResponse<Property> createProperty(@Valid @RequestBody PropertyCreateRequest request) {
        Long agentId = SecurityUtils.getCurrentUserId();
        Property property = propertyService.createProperty(request, agentId);
        return ApiResponse.success(property);
    }

    @PostMapping("/{propertyId}/media")
    public ApiResponse<PropertyMediaResponse> addPropertyMedia(
            @PathVariable Long propertyId,
            @Valid @RequestBody PropertyMediaCreateRequest request
    ) {
        Long agentId = SecurityUtils.getCurrentUserId();
        return ApiResponse.success(propertyService.addPropertyMedia(propertyId, request, agentId));
    }

    @GetMapping("/{propertyId}/media")
    public ApiResponse<List<PropertyMediaResponse>> getPropertyMedia(@PathVariable Long propertyId) {
        return ApiResponse.success(propertyService.getPropertyMedia(propertyId));
    }

    @PutMapping("/{propertyId}/media/{mediaId}")
    public ApiResponse<PropertyMediaResponse> updatePropertyMedia(
            @PathVariable Long propertyId,
            @PathVariable Long mediaId,
            @RequestBody PropertyMediaUpdateRequest request
    ) {
        Long agentId = SecurityUtils.getCurrentUserId();
        return ApiResponse.success(propertyService.updatePropertyMedia(propertyId, mediaId, request, agentId));
    }
}
