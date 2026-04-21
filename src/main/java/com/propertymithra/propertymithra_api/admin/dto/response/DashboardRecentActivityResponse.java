package com.propertymithra.propertymithra_api.admin.dto.response;

import com.propertymithra.propertymithra_api.agent.dto.response.AgentSummaryResponse;
import com.propertymithra.propertymithra_api.lead.dto.response.LeadResponse;
import com.propertymithra.propertymithra_api.property.dto.response.PropertyAdminResponse;

import java.util.List;

public class DashboardRecentActivityResponse {

    private List<AgentSummaryResponse> recentPendingAgents;
    private List<PropertyAdminResponse> recentPendingProperties;
    private List<LeadResponse> recentLeads;

    public List<AgentSummaryResponse> getRecentPendingAgents() {
        return recentPendingAgents;
    }

    public void setRecentPendingAgents(List<AgentSummaryResponse> recentPendingAgents) {
        this.recentPendingAgents = recentPendingAgents;
    }

    public List<PropertyAdminResponse> getRecentPendingProperties() {
        return recentPendingProperties;
    }

    public void setRecentPendingProperties(List<PropertyAdminResponse> recentPendingProperties) {
        this.recentPendingProperties = recentPendingProperties;
    }

    public List<LeadResponse> getRecentLeads() {
        return recentLeads;
    }

    public void setRecentLeads(List<LeadResponse> recentLeads) {
        this.recentLeads = recentLeads;
    }
}
