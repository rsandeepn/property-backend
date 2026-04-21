package com.propertymithra.propertymithra_api.lead.controller;


import com.propertymithra.propertymithra_api.common.dto.ApiResponse;
import com.propertymithra.propertymithra_api.lead.dto.request.LeadStatusUpdateRequest;
import com.propertymithra.propertymithra_api.lead.dto.response.LeadResponse;
import com.propertymithra.propertymithra_api.lead.service.LeadService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/admin/leads")
@RestController
public class AdminLeadController {

    private final LeadService leadService;

    public AdminLeadController(LeadService leadService) {
        this.leadService = leadService;
    }

    @GetMapping
    public ApiResponse<List<LeadResponse>> getAllLeads() {
        return ApiResponse.success(leadService.getAllLeads());
    }

    @PostMapping("/{leadId}/status")
    public ApiResponse<LeadResponse> updateLeadStatus(
            @PathVariable Long leadId,
            @Valid @RequestBody LeadStatusUpdateRequest request
    ) {
        return ApiResponse.success(leadService.updateLeadStatus(leadId, request));
    }
}
