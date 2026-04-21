package com.propertymithra.propertymithra_api.lead.entity;

import com.propertymithra.propertymithra_api.common.entity.AuditableEntity;
import com.propertymithra.propertymithra_api.common.enums.LeadStatus;
import jakarta.persistence.*;

@Entity
@Table(name = "leads")
public class Lead extends AuditableEntity {

    @Column(nullable = false, length = 120)
    private String buyerName;

    @Column(nullable = false, length = 20)
    private String phone;

    @Column(nullable = false)
    private Long propertyId;

    @Column(nullable = false)
    private Long assignedAgentId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private LeadStatus status = LeadStatus.NEW;

    @Column(nullable = false, length = 50)
    private String source = "WEB";

    @Column(length = 1000)
    private String notes;

    public String getBuyerName() {
        return buyerName;
    }

    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Long getPropertyId() {
        return propertyId;
    }

    public void setPropertyId(Long propertyId) {
        this.propertyId = propertyId;
    }

    public Long getAssignedAgentId() {
        return assignedAgentId;
    }

    public void setAssignedAgentId(Long assignedAgentId) {
        this.assignedAgentId = assignedAgentId;
    }

    public LeadStatus getStatus() {
        return status;
    }

    public void setStatus(LeadStatus status) {
        this.status = status;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
