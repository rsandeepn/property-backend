package com.propertymithra.propertymithra_api.property.dto.request;

import com.propertymithra.propertymithra_api.common.enums.VerificationStageType;
import jakarta.validation.constraints.NotNull;

public class PropertyVerificationUpdateRequest {

    @NotNull
    private VerificationStageType verificationStage;

    public VerificationStageType getVerificationStage() {
        return verificationStage;
    }

    public void setVerificationStage(VerificationStageType verificationStage) {
        this.verificationStage = verificationStage;
    }
}