package com.propertymithra.propertymithra_api.lead.controller;


import com.propertymithra.propertymithra_api.common.dto.ApiResponse;
import com.propertymithra.propertymithra_api.lead.dto.response.LeadResponse;
import com.propertymithra.propertymithra_api.lead.service.LeadService;
import com.propertymithra.propertymithra_api.security.SecurityUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/agent/leads")
@RestController
public class AgentLeadController {

    private final LeadService leadService;

    public AgentLeadController(LeadService leadService) {
        this.leadService = leadService;
    }

    @GetMapping
    public ApiResponse<List<LeadResponse>> getAgentLeads() {
        Long agentId = SecurityUtils.getCurrentUserId();
        return ApiResponse.success(leadService.getAgentLeads(agentId));
    }
}
