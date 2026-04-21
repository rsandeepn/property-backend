package com.propertymithra.propertymithra_api.property.dto.request;


import jakarta.validation.constraints.NotBlank;

public class PropertyApprovalRequest {

    @NotBlank
    private String action;

    private String remarks;

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
