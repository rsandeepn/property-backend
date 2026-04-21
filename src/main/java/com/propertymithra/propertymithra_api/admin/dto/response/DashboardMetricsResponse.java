package com.propertymithra.propertymithra_api.admin.dto.response;

public class DashboardMetricsResponse {

    private long totalAgents;
    private long approvedAgents;
    private long pendingAgents;

    private long totalProperties;
    private long pendingProperties;
    private long availableProperties;
    private long underNegotiationProperties;
    private long soldProperties;
    private long rejectedProperties;

    private long totalLeads;
    private long newLeads;
    private long contactedLeads;
    private long negotiationLeads;
    private long closedLeads;
    private long lostLeads;

    public long getTotalAgents() {
        return totalAgents;
    }

    public void setTotalAgents(long totalAgents) {
        this.totalAgents = totalAgents;
    }

    public long getApprovedAgents() {
        return approvedAgents;
    }

    public void setApprovedAgents(long approvedAgents) {
        this.approvedAgents = approvedAgents;
    }

    public long getPendingAgents() {
        return pendingAgents;
    }

    public void setPendingAgents(long pendingAgents) {
        this.pendingAgents = pendingAgents;
    }

    public long getTotalProperties() {
        return totalProperties;
    }

    public void setTotalProperties(long totalProperties) {
        this.totalProperties = totalProperties;
    }

    public long getPendingProperties() {
        return pendingProperties;
    }

    public void setPendingProperties(long pendingProperties) {
        this.pendingProperties = pendingProperties;
    }

    public long getAvailableProperties() {
        return availableProperties;
    }

    public void setAvailableProperties(long availableProperties) {
        this.availableProperties = availableProperties;
    }

    public long getUnderNegotiationProperties() {
        return underNegotiationProperties;
    }

    public void setUnderNegotiationProperties(long underNegotiationProperties) {
        this.underNegotiationProperties = underNegotiationProperties;
    }

    public long getSoldProperties() {
        return soldProperties;
    }

    public void setSoldProperties(long soldProperties) {
        this.soldProperties = soldProperties;
    }

    public long getRejectedProperties() {
        return rejectedProperties;
    }

    public void setRejectedProperties(long rejectedProperties) {
        this.rejectedProperties = rejectedProperties;
    }

    public long getTotalLeads() {
        return totalLeads;
    }

    public void setTotalLeads(long totalLeads) {
        this.totalLeads = totalLeads;
    }

    public long getNewLeads() {
        return newLeads;
    }

    public void setNewLeads(long newLeads) {
        this.newLeads = newLeads;
    }

    public long getContactedLeads() {
        return contactedLeads;
    }

    public void setContactedLeads(long contactedLeads) {
        this.contactedLeads = contactedLeads;
    }

    public long getNegotiationLeads() {
        return negotiationLeads;
    }

    public void setNegotiationLeads(long negotiationLeads) {
        this.negotiationLeads = negotiationLeads;
    }

    public long getClosedLeads() {
        return closedLeads;
    }

    public void setClosedLeads(long closedLeads) {
        this.closedLeads = closedLeads;
    }

    public long getLostLeads() {
        return lostLeads;
    }

    public void setLostLeads(long lostLeads) {
        this.lostLeads = lostLeads;
    }
}
