package com.propertymithra.propertymithra_api.agent.service;

import com.propertymithra.propertymithra_api.agent.dto.request.AgentApprovalRequest;
import com.propertymithra.propertymithra_api.agent.dto.request.AgentProfileUpdateRequest;
import com.propertymithra.propertymithra_api.agent.dto.request.AgentRegisterRequest;
import com.propertymithra.propertymithra_api.agent.dto.response.AgentProfileResponse;
import com.propertymithra.propertymithra_api.agent.dto.response.AgentSummaryResponse;
import com.propertymithra.propertymithra_api.agent.entity.Agent;
import com.propertymithra.propertymithra_api.agent.repository.AgentRepository;
import com.propertymithra.propertymithra_api.common.enums.AgentKycStatus;
import com.propertymithra.propertymithra_api.common.exception.BadRequestException;
import com.propertymithra.propertymithra_api.common.exception.ResourceNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AgentService {

    private final AgentRepository agentRepository;
    private final PasswordEncoder passwordEncoder;

    public AgentService(AgentRepository agentRepository, PasswordEncoder passwordEncoder) {
        this.agentRepository = agentRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public Long registerAgent(AgentRegisterRequest request) {
        validateAgentRegistration(request);

        Agent agent = new Agent();
        agent.setFullName(request.getFullName());
        agent.setPhone(request.getPhone());
        agent.setEmail(normalizeEmail(request.getEmail()));
//        agent.setPasswordHash(request.getPassword());
        agent.setPasswordHash(
                request.getPassword() == null || request.getPassword().isBlank()
                        ? null
                        : passwordEncoder.encode(request.getPassword())
        );
        agent.setAadhaarDocumentUrl(request.getAadhaarDocumentUrl());
        agent.setPanDocumentUrl(request.getPanDocumentUrl());
        agent.setKycStatus(AgentKycStatus.PENDING);
        agent.setApproved(false);

        return agentRepository.save(agent).getId();
    }

    @Transactional(readOnly = true)
    public AgentProfileResponse getAgentById(Long agentId) {
        Agent agent = agentRepository.findById(agentId)
                .orElseThrow(() -> new ResourceNotFoundException("Agent not found"));

        return mapToProfileResponse(agent);
    }

    @Transactional
    public AgentProfileResponse updateAgentProfile(Long agentId, AgentProfileUpdateRequest request) {
        Agent agent = agentRepository.findById(agentId)
                .orElseThrow(() -> new ResourceNotFoundException("Agent not found"));

        if (request.getFullName() != null && !request.getFullName().isBlank()) {
            agent.setFullName(request.getFullName().trim());
        }

        if (request.getEmail() != null && !request.getEmail().isBlank()) {
            String normalizedEmail = normalizeEmail(request.getEmail());

            if (!normalizedEmail.equalsIgnoreCase(agent.getEmail())
                    && agentRepository.existsByEmail(normalizedEmail)) {
                throw new BadRequestException("Email already registered");
            }

            agent.setEmail(normalizedEmail);
        }

        if (request.getAadhaarDocumentUrl() != null) {
            agent.setAadhaarDocumentUrl(request.getAadhaarDocumentUrl());
        }

        if (request.getPanDocumentUrl() != null) {
            agent.setPanDocumentUrl(request.getPanDocumentUrl());
        }

        Agent savedAgent = agentRepository.save(agent);
        return mapToProfileResponse(savedAgent);
    }

    @Transactional(readOnly = true)
    public List<AgentSummaryResponse> getPendingAgents() {
        return agentRepository.findByApprovedFalse()
                .stream()
                .map(this::mapToSummaryResponse)
                .toList();
    }

    @Transactional
    public AgentProfileResponse reviewAgent(Long agentId, AgentApprovalRequest request) {
        Agent agent = agentRepository.findById(agentId)
                .orElseThrow(() -> new ResourceNotFoundException("Agent not found"));

        String action = request.getAction().trim().toUpperCase();

        if ("APPROVE".equals(action)) {
            agent.setApproved(true);
            agent.setKycStatus(AgentKycStatus.APPROVED);
        } else if ("REJECT".equals(action)) {
            agent.setApproved(false);
            agent.setKycStatus(AgentKycStatus.REJECTED);
        } else {
            throw new BadRequestException("Invalid action. Supported actions: APPROVE, REJECT");
        }

        agent.setApprovalRemarks(request.getRemarks());

        Agent savedAgent = agentRepository.save(agent);
        return mapToProfileResponse(savedAgent);
    }

    @Transactional(readOnly = true)
    public Agent getAgentEntity(Long agentId) {
        return agentRepository.findById(agentId)
                .orElseThrow(() -> new ResourceNotFoundException("Agent not found"));
    }

    private void validateAgentRegistration(AgentRegisterRequest request) {
        if (agentRepository.existsByPhone(request.getPhone())) {
            throw new BadRequestException("Phone number already registered");
        }

        String email = normalizeEmail(request.getEmail());
        if (email != null && agentRepository.existsByEmail(email)) {
            throw new BadRequestException("Email already registered");
        }
    }

    private String normalizeEmail(String email) {
        if (email == null || email.isBlank()) {
            return null;
        }
        return email.trim().toLowerCase();
    }

    private AgentProfileResponse mapToProfileResponse(Agent agent) {
        AgentProfileResponse response = new AgentProfileResponse();
        response.setId(agent.getId());
        response.setFullName(agent.getFullName());
        response.setPhone(agent.getPhone());
        response.setEmail(agent.getEmail());
        response.setKycStatus(agent.getKycStatus().name());
        response.setRecordStatus(agent.getRecordStatus().name());
        response.setAadhaarDocumentUrl(agent.getAadhaarDocumentUrl());
        response.setPanDocumentUrl(agent.getPanDocumentUrl());
        response.setApproved(agent.isApproved());
        response.setApprovalRemarks(agent.getApprovalRemarks());
        response.setCreatedAt(agent.getCreatedAt());
        response.setUpdatedAt(agent.getUpdatedAt());
        return response;
    }

    public AgentSummaryResponse mapToSummaryResponse(Agent agent) {
        AgentSummaryResponse response = new AgentSummaryResponse();
        response.setId(agent.getId());
        response.setFullName(agent.getFullName());
        response.setPhone(agent.getPhone());
        response.setEmail(agent.getEmail());
        response.setKycStatus(agent.getKycStatus().name());
        response.setApproved(agent.isApproved());
        return response;
    }
}
