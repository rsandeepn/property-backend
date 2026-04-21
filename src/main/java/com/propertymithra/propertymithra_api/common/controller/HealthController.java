package com.propertymithra.propertymithra_api.common.controller;

import com.propertymithra.propertymithra_api.common.dto.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/public/health")
@RestController
public class HealthController {
    @GetMapping
    public ApiResponse<String> health() {
        return ApiResponse.success("PropertyMithra API is up and running");
    }
}
