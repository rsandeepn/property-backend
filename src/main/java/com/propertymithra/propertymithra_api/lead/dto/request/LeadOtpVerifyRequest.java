package com.propertymithra.propertymithra_api.lead.dto.request;

import jakarta.validation.constraints.NotBlank;

public class LeadOtpVerifyRequest {

    @NotBlank
    private String referenceId;

    @NotBlank
    private String phone;

    @NotBlank
    private String otp;

    public String getReferenceId() {
        return referenceId;
    }

    public void setReferenceId(String referenceId) {
        this.referenceId = referenceId;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }
}
