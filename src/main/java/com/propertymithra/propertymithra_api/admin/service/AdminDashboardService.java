package com.propertymithra.propertymithra_api.admin.service;

import com.propertymithra.propertymithra_api.admin.dto.response.DashboardMetricsResponse;
import com.propertymithra.propertymithra_api.agent.repository.AgentRepository;
import com.propertymithra.propertymithra_api.common.enums.LeadStatus;
import com.propertymithra.propertymithra_api.common.enums.PropertyStatus;
import com.propertymithra.propertymithra_api.lead.repository.LeadRepository;
import com.propertymithra.propertymithra_api.property.repository.PropertyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.propertymithra.propertymithra_api.admin.dto.response.DashboardRecentActivityResponse;
import com.propertymithra.propertymithra_api.agent.dto.response.AgentSummaryResponse;
import com.propertymithra.propertymithra_api.agent.service.AgentService;
import com.propertymithra.propertymithra_api.lead.dto.response.LeadResponse;
import com.propertymithra.propertymithra_api.lead.service.LeadService;
import com.propertymithra.propertymithra_api.property.dto.response.PropertyAdminResponse;
import com.propertymithra.propertymithra_api.property.service.PropertyService;
import org.springframework.data.domain.PageRequest;

import java.util.List;

@Service
public class AdminDashboardService {

    private final AgentRepository agentRepository;
    private final PropertyRepository propertyRepository;
    private final LeadRepository leadRepository;
    private final AgentService agentService;
    private final PropertyService propertyService;
    private final LeadService leadService;

    public AdminDashboardService(AgentRepository agentRepository,
                                 PropertyRepository propertyRepository,
                                 LeadRepository leadRepository,
                                 AgentService agentService,
                                 PropertyService propertyService,
                                 LeadService leadService) {
        this.agentRepository = agentRepository;
        this.propertyRepository = propertyRepository;
        this.leadRepository = leadRepository;
        this.agentService = agentService;
        this.propertyService = propertyService;
        this.leadService = leadService;
    }

    @Transactional(readOnly = true)
    public DashboardMetricsResponse getDashboardMetrics() {
        DashboardMetricsResponse response = new DashboardMetricsResponse();

        long approvedAgents = agentRepository.countByApprovedTrue();
        long pendingAgents = agentRepository.countByApprovedFalse();
        long totalAgents = approvedAgents + pendingAgents;

        long pendingProperties = propertyRepository.countByPropertyStatus(PropertyStatus.PENDING_REVIEW);
        long availableProperties = propertyRepository.countByPropertyStatus(PropertyStatus.AVAILABLE);
        long underNegotiationProperties = propertyRepository.countByPropertyStatus(PropertyStatus.UNDER_NEGOTIATION);
        long soldProperties = propertyRepository.countByPropertyStatus(PropertyStatus.SOLD);
        long rejectedProperties = propertyRepository.countByPropertyStatus(PropertyStatus.REJECTED);
        long totalProperties = pendingProperties + availableProperties + underNegotiationProperties + soldProperties + rejectedProperties;

        long newLeads = leadRepository.countByStatus(LeadStatus.NEW);
        long contactedLeads = leadRepository.countByStatus(LeadStatus.CONTACTED);
        long negotiationLeads = leadRepository.countByStatus(LeadStatus.NEGOTIATION);
        long closedLeads = leadRepository.countByStatus(LeadStatus.CLOSED);
        long lostLeads = leadRepository.countByStatus(LeadStatus.LOST);
        long totalLeads = newLeads + contactedLeads + negotiationLeads + closedLeads + lostLeads;

        response.setTotalAgents(totalAgents);
        response.setApprovedAgents(approvedAgents);
        response.setPendingAgents(pendingAgents);

        response.setTotalProperties(totalProperties);
        response.setPendingProperties(pendingProperties);
        response.setAvailableProperties(availableProperties);
        response.setUnderNegotiationProperties(underNegotiationProperties);
        response.setSoldProperties(soldProperties);
        response.setRejectedProperties(rejectedProperties);

        response.setTotalLeads(totalLeads);
        response.setNewLeads(newLeads);
        response.setContactedLeads(contactedLeads);
        response.setNegotiationLeads(negotiationLeads);
        response.setClosedLeads(closedLeads);
        response.setLostLeads(lostLeads);

        return response;
    }

    @Transactional(readOnly = true)
    public DashboardRecentActivityResponse getRecentActivity(int limit) {
        int safeLimit = limit <= 0 ? 5 : Math.min(limit, 20);

        List<AgentSummaryResponse> recentPendingAgents = agentRepository
                .findByApprovedFalseOrderByCreatedAtDesc(PageRequest.of(0, safeLimit))
                .stream()
                .map(agentService::mapToSummaryResponse)
                .toList();

        List<PropertyAdminResponse> recentPendingProperties = propertyRepository
                .findByPropertyStatusOrderByCreatedAtDesc(PropertyStatus.PENDING_REVIEW, PageRequest.of(0, safeLimit))
                .stream()
                .map(propertyService::mapToAdminResponse)
                .toList();

        List<LeadResponse> recentLeads = leadRepository
                .findAllByOrderByCreatedAtDesc(PageRequest.of(0, safeLimit))
                .stream()
                .map(leadService::mapToResponse)
                .toList();

        DashboardRecentActivityResponse response = new DashboardRecentActivityResponse();
        response.setRecentPendingAgents(recentPendingAgents);
        response.setRecentPendingProperties(recentPendingProperties);
        response.setRecentLeads(recentLeads);

        return response;
    }
}
