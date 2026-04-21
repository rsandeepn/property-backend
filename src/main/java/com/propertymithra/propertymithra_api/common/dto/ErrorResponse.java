package com.propertymithra.propertymithra_api.common.dto;

import java.time.OffsetDateTime;

public class ErrorResponse {

    private final String code;
    private final String message;
    private final OffsetDateTime offsetDateTime;

    public ErrorResponse(String code, String message) {
        this.code = code;
        this.message = message;
        this.offsetDateTime = OffsetDateTime.now();
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public OffsetDateTime getOffsetDateTime() {
        return offsetDateTime;
    }
}
