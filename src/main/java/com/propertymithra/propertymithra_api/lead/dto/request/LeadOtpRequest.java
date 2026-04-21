package com.propertymithra.propertymithra_api.lead.dto.request;

import jakarta.validation.constraints.NotBlank;

public class LeadOtpRequest {

    @NotBlank
    private String phone;

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
