package com.propertymithra.propertymithra_api.lead.controller;

import com.propertymithra.propertymithra_api.common.dto.ApiResponse;
import com.propertymithra.propertymithra_api.lead.dto.request.CreateLeadRequest;
import com.propertymithra.propertymithra_api.lead.dto.response.ContactRevealResponse;
import com.propertymithra.propertymithra_api.lead.dto.response.LeadResponse;
import com.propertymithra.propertymithra_api.lead.service.LeadService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/public/leads")
@RestController
public class PublicLeadController {

    private final LeadService leadService;

    public PublicLeadController(LeadService leadService) {
        this.leadService = leadService;
    }

    @PostMapping
    public ApiResponse<LeadResponse> createLead(@Valid @RequestBody CreateLeadRequest request) {
        return ApiResponse.success(leadService.createLead(request));
    }

    @GetMapping("/reveal-contact")
    public ApiResponse<ContactRevealResponse> revealContact(
            @RequestParam Long propertyId,
            @RequestParam String otpReferenceId,
            @RequestParam String phone
    ) {
        return ApiResponse.success(leadService.revealContact(propertyId, otpReferenceId, phone));
    }
}
