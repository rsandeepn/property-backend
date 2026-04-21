package com.propertymithra.propertymithra_api.agent.controller;

import com.propertymithra.propertymithra_api.agent.dto.request.AgentProfileUpdateRequest;
import com.propertymithra.propertymithra_api.agent.dto.request.AgentRegisterRequest;
import com.propertymithra.propertymithra_api.agent.dto.response.AgentProfileResponse;
import com.propertymithra.propertymithra_api.common.dto.ApiResponse;
import com.propertymithra.propertymithra_api.agent.service.AgentService;
import com.propertymithra.propertymithra_api.security.SecurityUtils;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
@RequestMapping("/api/agent")
@RestController
public class AgentRegistrationController {

    private final AgentService agentService;

    public AgentRegistrationController(AgentService agentService) {
        this.agentService = agentService;
    }

    @PostMapping("/register")
    public ApiResponse<Long> registerAgent(@Valid @RequestBody AgentRegisterRequest request) {
        return ApiResponse.success(agentService.registerAgent(request));
    }

    @GetMapping("/{agentId}/profile")
    public ApiResponse<AgentProfileResponse> getAgentProfile(@PathVariable Long agentId) {
        return ApiResponse.success(agentService.getAgentById(agentId));
    }

    @PutMapping("/{agentId}/profile")
    public ApiResponse<AgentProfileResponse> updateAgentProfile(
            @PathVariable Long agentId,
            @RequestBody AgentProfileUpdateRequest request
    ) {
        return ApiResponse.success(agentService.updateAgentProfile(agentId, request));
    }

    @GetMapping("/me")
    public ApiResponse<AgentProfileResponse> getMyProfile() {
        return ApiResponse.success(agentService.getAgentById(SecurityUtils.getCurrentUserId()));
    }

    @PutMapping("/me")
    public ApiResponse<AgentProfileResponse> updateMyProfile(
            @RequestBody AgentProfileUpdateRequest request
    ) {
        return ApiResponse.success(agentService.updateAgentProfile(SecurityUtils.getCurrentUserId(), request));
    }
}
