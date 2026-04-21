package com.propertymithra.propertymithra_api.property.controller;

import com.propertymithra.propertymithra_api.common.dto.ApiResponse;
import com.propertymithra.propertymithra_api.common.dto.PageResponse;
import com.propertymithra.propertymithra_api.property.dto.request.PropertySearchRequest;
import com.propertymithra.propertymithra_api.property.dto.response.PropertyDetailResponse;
import com.propertymithra.propertymithra_api.property.service.PropertyService;
import com.propertymithra.propertymithra_api.property.dto.response.PropertySummaryResponse;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import java.util.List;

@RequestMapping("/api/public/properties")
@RestController
@Tag(name = "Public Properties", description = "Public property browsing APIs")
public class PublicPropertyController {
    private final PropertyService propertyService;

    public PublicPropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    @GetMapping
    @Operation(summary = "Get all properties")
    public ApiResponse<List<PropertySummaryResponse>> getAllProperties() {
        return ApiResponse.success(propertyService.getAllProperties());
    }

    @GetMapping("/search")
    @Operation(summary = "Search properties with filters")
    public ApiResponse<PageResponse<PropertySummaryResponse>> searchProperties(
            @ModelAttribute PropertySearchRequest request) {
        return ApiResponse.success(propertyService.searchProperties(request));
    }

    @GetMapping("/{slug}")
    @Operation(summary = "Get property detail by slug")
    public ApiResponse<PropertyDetailResponse> getPropertyBySlug(@PathVariable String slug) {
        return ApiResponse.success(propertyService.getPropertyBySlug(slug));
    }
}
