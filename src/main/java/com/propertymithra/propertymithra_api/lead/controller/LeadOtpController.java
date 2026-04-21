package com.propertymithra.propertymithra_api.lead.controller;

import com.propertymithra.propertymithra_api.common.dto.ApiResponse;
import com.propertymithra.propertymithra_api.lead.dto.request.LeadOtpRequest;
import com.propertymithra.propertymithra_api.lead.dto.request.LeadOtpVerifyRequest;
import com.propertymithra.propertymithra_api.lead.dto.response.OtpInitiateResponse;
import com.propertymithra.propertymithra_api.lead.service.OtpService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/public/otp")
@RestController
public class LeadOtpController {

    private final OtpService otpService;

    public LeadOtpController(OtpService otpService) {
        this.otpService = otpService;
    }

    @PostMapping("/send")
    public ApiResponse<OtpInitiateResponse> sendOtp(@Valid @RequestBody LeadOtpRequest request) {
        String referenceId = otpService.initiateOtp(request.getPhone());

        OtpInitiateResponse response = new OtpInitiateResponse();
        response.setReferenceId(referenceId);

        return ApiResponse.success(response);
    }

    @PostMapping("/verify")
    public ApiResponse<String> verifyOtp(@Valid @RequestBody LeadOtpVerifyRequest request) {
        otpService.verifyOtp(request.getReferenceId(), request.getPhone(), request.getOtp());
        return ApiResponse.success("OTP verified successfully");
    }
}