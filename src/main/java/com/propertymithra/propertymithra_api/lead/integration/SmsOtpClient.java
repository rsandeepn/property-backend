package com.propertymithra.propertymithra_api.lead.integration;

public interface SmsOtpClient {

    void sendOtp(String phone, String referenceId);

    boolean verifyOtp(String phone, String referenceId, String otp);
}
