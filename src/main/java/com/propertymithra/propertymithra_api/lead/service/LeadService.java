package com.propertymithra.propertymithra_api.lead.service;

import com.propertymithra.propertymithra_api.common.enums.LeadStatus;
import com.propertymithra.propertymithra_api.common.exception.BadRequestException;
import com.propertymithra.propertymithra_api.common.exception.ResourceNotFoundException;
import com.propertymithra.propertymithra_api.lead.dto.request.CreateLeadRequest;
import com.propertymithra.propertymithra_api.lead.dto.request.LeadStatusUpdateRequest;
import com.propertymithra.propertymithra_api.lead.dto.response.ContactRevealResponse;
import com.propertymithra.propertymithra_api.lead.dto.response.LeadResponse;
import com.propertymithra.propertymithra_api.lead.entity.Lead;
import com.propertymithra.propertymithra_api.lead.repository.LeadRepository;
import com.propertymithra.propertymithra_api.property.entity.Property;
import com.propertymithra.propertymithra_api.property.repository.PropertyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;

@Service
public class LeadService {

    private final LeadRepository leadRepository;
    private final PropertyRepository propertyRepository;
    private final OtpService otpService;

    public LeadService(LeadRepository leadRepository,
                       PropertyRepository propertyRepository,
                       OtpService otpService) {
        this.leadRepository = leadRepository;
        this.propertyRepository = propertyRepository;
        this.otpService = otpService;
    }

    @Transactional
    public LeadResponse createLead(CreateLeadRequest request) {
        boolean verified = otpService.isPhoneVerified(request.getOtpReferenceId(), request.getPhone());
        if (!verified) {
            throw new BadRequestException("Phone number is not verified");
        }

        Property property = propertyRepository.findById(request.getPropertyId())
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        LocalDateTime last24Hours = LocalDateTime.now().minusHours(24);
        boolean duplicateExists = leadRepository.existsByPhoneAndPropertyIdAndCreatedAtAfter(
                request.getPhone(),
                request.getPropertyId(),
                last24Hours
        );

        if (duplicateExists) {
            throw new BadRequestException("Duplicate lead already exists within 24 hours");
        }

        Lead lead = new Lead();
        lead.setBuyerName(request.getBuyerName());
        lead.setPhone(request.getPhone());
        lead.setPropertyId(request.getPropertyId());
        lead.setAssignedAgentId(property.getAgentId());
        lead.setStatus(LeadStatus.NEW);
        lead.setSource("WEB");

        Lead savedLead = leadRepository.save(lead);
        return mapToResponse(savedLead);
    }

    @Transactional(readOnly = true)
    public ContactRevealResponse revealContact(Long propertyId, String otpReferenceId, String phone) {
        boolean verified = otpService.isPhoneVerified(otpReferenceId, phone);
        if (!verified) {
            throw new BadRequestException("Phone number is not verified");
        }

        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        ContactRevealResponse response = new ContactRevealResponse();
        response.setPropertyId(propertyId);
        response.setAgentId(property.getAgentId());
        response.setMessage("OTP verified successfully. Contact can now be revealed on frontend.");
        return response;
    }

    @Transactional(readOnly = true)
    public List<LeadResponse> getAllLeads() {
        return leadRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<LeadResponse> getAgentLeads(Long agentId) {
        return leadRepository.findByAssignedAgentId(agentId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional
    public LeadResponse updateLeadStatus(Long leadId, LeadStatusUpdateRequest request) {
        Lead lead = leadRepository.findById(leadId)
                .orElseThrow(() -> new ResourceNotFoundException("Lead not found"));

        lead.setStatus(request.getStatus());

        if (request.getNotes() != null) {
            lead.setNotes(request.getNotes());
        }

        Lead savedLead = leadRepository.save(lead);
        return mapToResponse(savedLead);
    }

    public LeadResponse mapToResponse(Lead lead) {
        LeadResponse response = new LeadResponse();
        response.setId(lead.getId());
        response.setBuyerName(lead.getBuyerName());
        response.setPhone(lead.getPhone());
        response.setPropertyId(lead.getPropertyId());
        response.setAssignedAgentId(lead.getAssignedAgentId());
        response.setStatus(lead.getStatus().name());
        response.setSource(lead.getSource());
        response.setNotes(lead.getNotes());
        response.setCreatedAt(lead.getCreatedAt());
        response.setUpdatedAt(lead.getUpdatedAt());
        return response;
    }
}