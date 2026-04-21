package com.propertymithra.propertymithra_api.lead.integration;

import org.springframework.stereotype.Component;

@Component
public class DummySmsOtpClient implements SmsOtpClient {

    @Override
    public void sendOtp(String phone, String referenceId) {
        System.out.println("Sending OTP to " + phone + " with ref " + referenceId);
    }

    @Override
    public boolean verifyOtp(String phone, String referenceId, String otp) {
        return "123456".equals(otp);
    }
}
