package com.propertymithra.propertymithra_api.lead.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateLeadRequest {

    @NotBlank
    private String buyerName;

    @NotBlank
    private String phone;

    @NotNull
    private Long propertyId;

    @NotBlank
    private String otpReferenceId;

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

    public String getOtpReferenceId() {
        return otpReferenceId;
    }

    public void setOtpReferenceId(String otpReferenceId) {
        this.otpReferenceId = otpReferenceId;
    }
}
