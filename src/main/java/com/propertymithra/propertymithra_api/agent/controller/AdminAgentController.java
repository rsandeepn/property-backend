package com.propertymithra.propertymithra_api.agent.controller;

import com.propertymithra.propertymithra_api.agent.dto.request.AgentApprovalRequest;
import com.propertymithra.propertymithra_api.agent.dto.response.AgentProfileResponse;
import com.propertymithra.propertymithra_api.agent.dto.response.AgentSummaryResponse;
import com.propertymithra.propertymithra_api.agent.service.AgentService;
import com.propertymithra.propertymithra_api.common.dto.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/admin/agents")
@RestController
public class AdminAgentController {

    private final AgentService agentService;

    public AdminAgentController(AgentService agentService) {
        this.agentService = agentService;
    }

    @GetMapping("/pending")
    public ApiResponse<List<AgentSummaryResponse>> getPendingAgents() {
        return ApiResponse.success(agentService.getPendingAgents());
    }

    @PostMapping("/{agentId}/review")
    public ApiResponse<AgentProfileResponse> reviewAgent(
            @PathVariable Long agentId,
            @Valid @RequestBody AgentApprovalRequest request
    ) {
        return ApiResponse.success(agentService.reviewAgent(agentId, request));
    }
}
