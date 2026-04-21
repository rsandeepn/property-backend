package com.propertymithra.propertymithra_api.lead.service;

import com.propertymithra.propertymithra_api.common.exception.BadRequestException;
import com.propertymithra.propertymithra_api.lead.entity.OtpTransaction;
import com.propertymithra.propertymithra_api.lead.integration.SmsOtpClient;
import com.propertymithra.propertymithra_api.lead.repository.OtpTransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.UUID;

@Service
public class OtpService {

    private final OtpTransactionRepository otpTransactionRepository;
    private final SmsOtpClient smsOtpClient;

    public OtpService(OtpTransactionRepository otpTransactionRepository,
                      SmsOtpClient smsOtpClient) {
        this.otpTransactionRepository = otpTransactionRepository;
        this.smsOtpClient = smsOtpClient;
    }

    @Transactional
    public String initiateOtp(String phone) {
        String referenceId = UUID.randomUUID().toString();

        smsOtpClient.sendOtp(phone, referenceId);

        OtpTransaction otpTransaction = new OtpTransaction();
        otpTransaction.setPhone(phone);
        otpTransaction.setReferenceId(referenceId);
        otpTransaction.setExpiresAt(LocalDateTime.now().plusMinutes(5));

        otpTransactionRepository.save(otpTransaction);
        return referenceId;
    }

    @Transactional
    public void verifyOtp(String referenceId, String phone, String otp) {
        OtpTransaction transaction = otpTransactionRepository.findByReferenceId(referenceId)
                .orElseThrow(() -> new BadRequestException("Invalid OTP reference"));

        if (!transaction.getPhone().equals(phone)) {
            throw new BadRequestException("Phone mismatch");
        }

        if (transaction.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new BadRequestException("OTP expired");
        }

        boolean valid = smsOtpClient.verifyOtp(phone, referenceId, otp);
        if (!valid) {
            throw new BadRequestException("Invalid OTP");
        }

        transaction.setVerified(true);
        otpTransactionRepository.save(transaction);
    }

    @Transactional(readOnly = true)
    public boolean isPhoneVerified(String referenceId, String phone) {
        return otpTransactionRepository.findByReferenceId(referenceId)
                .filter(tx -> tx.getPhone().equals(phone))
                .filter(OtpTransaction::isVerified)
                .isPresent();
    }
}
