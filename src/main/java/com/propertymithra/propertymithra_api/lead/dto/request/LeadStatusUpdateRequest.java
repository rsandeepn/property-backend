package com.propertymithra.propertymithra_api.lead.dto.request;

import com.propertymithra.propertymithra_api.common.enums.LeadStatus;
import jakarta.validation.constraints.NotNull;

public class LeadStatusUpdateRequest {

    @NotNull
    private LeadStatus status;

    private String notes;

    public LeadStatus getStatus() {
        return status;
    }

    public void setStatus(LeadStatus status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
