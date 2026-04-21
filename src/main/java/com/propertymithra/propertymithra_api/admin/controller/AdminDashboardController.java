package com.propertymithra.propertymithra_api.admin.controller;

import com.propertymithra.propertymithra_api.admin.dto.response.DashboardMetricsResponse;
import com.propertymithra.propertymithra_api.admin.dto.response.DashboardRecentActivityResponse;
import com.propertymithra.propertymithra_api.admin.service.AdminDashboardService;
import com.propertymithra.propertymithra_api.common.dto.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/admin/dashboard")
@RestController
public class AdminDashboardController {

    private final AdminDashboardService adminDashboardService;

    public AdminDashboardController(AdminDashboardService adminDashboardService) {
        this.adminDashboardService = adminDashboardService;
    }

    @GetMapping("/metrics")
    public ApiResponse<DashboardMetricsResponse> getDashboardMetrics() {
        return ApiResponse.success(adminDashboardService.getDashboardMetrics());
    }

    @GetMapping("/recent-activity")
    public ApiResponse<DashboardRecentActivityResponse> getRecentActivity(
            @RequestParam(defaultValue = "5") int limit
    ) {
        return ApiResponse.success(adminDashboardService.getRecentActivity(limit));
    }
}
