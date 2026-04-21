package com.propertymithra.propertymithra_api.property.dto.request;

import com.propertymithra.propertymithra_api.common.enums.PropertyStatus;
import jakarta.validation.constraints.NotNull;

public class PropertyStatusUpdateRequest {

    @NotNull
    private PropertyStatus propertyStatus;

    public PropertyStatus getPropertyStatus() {
        return propertyStatus;
    }

    public void setPropertyStatus(PropertyStatus propertyStatus) {
        this.propertyStatus = propertyStatus;
    }
}