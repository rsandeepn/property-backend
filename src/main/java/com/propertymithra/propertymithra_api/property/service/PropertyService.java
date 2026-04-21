package com.propertymithra.propertymithra_api.property.service;

import com.propertymithra.propertymithra_api.common.enums.PropertyStatus;
import com.propertymithra.propertymithra_api.common.enums.VerificationStageType;
import com.propertymithra.propertymithra_api.common.exception.BadRequestException;
import com.propertymithra.propertymithra_api.common.exception.ForbiddenException;
import com.propertymithra.propertymithra_api.common.exception.ResourceNotFoundException;
import com.propertymithra.propertymithra_api.common.util.PropertyCodeGenerator;
import com.propertymithra.propertymithra_api.common.util.SlugUtil;
import com.propertymithra.propertymithra_api.property.dto.request.PropertyCreateRequest;
import com.propertymithra.propertymithra_api.property.dto.response.PropertyDetailResponse;
import com.propertymithra.propertymithra_api.property.dto.response.PropertySummaryResponse;
import com.propertymithra.propertymithra_api.property.entity.Property;
import com.propertymithra.propertymithra_api.property.repository.PropertyRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.propertymithra.propertymithra_api.common.dto.PageResponse;
import com.propertymithra.propertymithra_api.property.dto.request.PropertySearchRequest;
import com.propertymithra.propertymithra_api.property.repository.PropertySpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import com.propertymithra.propertymithra_api.common.enums.VerificationStageType;
import com.propertymithra.propertymithra_api.property.dto.request.PropertyApprovalRequest;
import com.propertymithra.propertymithra_api.property.dto.request.PropertyStatusUpdateRequest;
import com.propertymithra.propertymithra_api.property.dto.request.PropertyVerificationUpdateRequest;
import com.propertymithra.propertymithra_api.property.dto.response.PropertyAdminResponse;
import com.propertymithra.propertymithra_api.common.enums.MediaType;
import com.propertymithra.propertymithra_api.property.dto.request.PropertyMediaCreateRequest;
import com.propertymithra.propertymithra_api.property.dto.request.PropertyMediaUpdateRequest;
import com.propertymithra.propertymithra_api.property.dto.response.PropertyMediaResponse;
import com.propertymithra.propertymithra_api.property.entity.PropertyMedia;
import com.propertymithra.propertymithra_api.property.repository.PropertyMediaRepository;
import com.propertymithra.propertymithra_api.agent.entity.Agent;
import com.propertymithra.propertymithra_api.agent.service.AgentService;

import java.util.List;

@Service
public class PropertyService {

    private final PropertyRepository propertyRepository;
    private final PropertyMediaRepository propertyMediaRepository;
    private final AgentService agentService;

    public PropertyService(PropertyRepository propertyRepository, PropertyMediaRepository propertyMediaRepository, AgentService agentService) {
        this.propertyRepository = propertyRepository;
        this.propertyMediaRepository = propertyMediaRepository;
        this.agentService = agentService;
    }

    @Transactional
    public Property createProperty(PropertyCreateRequest request, Long agentId) {
        Agent agent = agentService.getAgentEntity(agentId);

        if (!agent.isApproved()) {
            throw new BadRequestException("Only approved agents can create property listings");
        }
        validateDuplicateProperty(request);
        Property property = new Property();
        property.setPropertyCode(PropertyCodeGenerator.generate(request.getDistrict()));
        property.setTitle(request.getTitle());
        property.setSlug(generateUniqueSlug(request.getTitle()));
        System.out.println("Step 4: slug generated");

        property.setDistrict(request.getDistrict());
        property.setCategory(request.getCategory());
        property.setPrice(request.getPrice());
        property.setLandSize(request.getLandSize());
        property.setDescription(request.getDescription());
        property.setSurveyNumber(request.getSurveyNumber());
        property.setLayoutName(request.getLayoutName());
        property.setPlotNumber(request.getPlotNumber());
        property.setLatitude(request.getLatitude());
        property.setLongitude(request.getLongitude());
        property.setAgentId(agentId);
        property.setPropertyStatus(PropertyStatus.PENDING_REVIEW);
        property.setVerificationStage(VerificationStageType.BASIC_DETAILS_CONFIRMED);

        try {
            System.out.println("Step 5: before save");
            Property saved = propertyRepository.saveAndFlush(property);
            System.out.println("Step 6: after save");
            System.out.println("Saved ID: " + saved.getId());
            System.out.println("Created At: " + saved.getCreatedAt());
            System.out.println("Updated At: " + saved.getUpdatedAt());
            return saved;
        } catch (Exception e) {
            System.out.println("SAVE FAILED");
            e.printStackTrace();
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public PropertyDetailResponse getPropertyBySlug(String slug) {
        Property property = propertyRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        return mapToDetailResponse(property);
    }

    @Transactional(readOnly = true)
    public List<PropertySummaryResponse> getAllProperties() {
        return propertyRepository.findAll()
                .stream()
                .map(this::mapToSummaryResponse)
                .toList();
    }

    private void validateDuplicateProperty(PropertyCreateRequest request) {
        if (request.getSurveyNumber() == null || request.getSurveyNumber().isBlank()) {
            return;
        }

        boolean exists = propertyRepository.existsBySurveyNumberAndLayoutNameAndPlotNumber(
                request.getSurveyNumber(),
                request.getLayoutName(),
                request.getPlotNumber()
        );

        if (exists) {
            throw new BadRequestException("Duplicate property already exists");
        }
    }

    private String generateUniqueSlug(String title) {
        String baseSlug = SlugUtil.toSlug(title);
        String finalSlug = baseSlug;
        int counter = 1;

        while (propertyRepository.existsBySlug(finalSlug)) {
            finalSlug = baseSlug + "-" + counter;
            counter++;
        }

        return finalSlug;
    }

    private PropertyDetailResponse mapToDetailResponse(Property property) {
        PropertyDetailResponse response = new PropertyDetailResponse();
        response.setId(property.getId());
        response.setPropertyCode(property.getPropertyCode());
        response.setTitle(property.getTitle());
        response.setSlug(property.getSlug());
        response.setDistrict(property.getDistrict());
        response.setCategory(property.getCategory().name());
        response.setPropertyStatus(property.getPropertyStatus().name());
        response.setVerificationStage(property.getVerificationStage().name());
        response.setPrice(property.getPrice());
        response.setLandSize(property.getLandSize());
        response.setDescription(property.getDescription());
        response.setSurveyNumber(property.getSurveyNumber());
        response.setLayoutName(property.getLayoutName());
        response.setPlotNumber(property.getPlotNumber());
        response.setLatitude(property.getLatitude());
        response.setLongitude(property.getLongitude());
        response.setAgentId(property.getAgentId());
        response.setMedia(
                propertyMediaRepository.findByPropertyIdAndActiveTrueOrderByDisplayOrderAscIdAsc(property.getId())
                        .stream()
                        .map(this::mapToMediaResponse)
                        .toList()
        );
        return response;
    }

    public PropertySummaryResponse mapToSummaryResponse(Property property) {
        PropertySummaryResponse response = new PropertySummaryResponse();
        response.setId(property.getId());
        response.setPropertyCode(property.getPropertyCode());
        response.setTitle(property.getTitle());
        response.setSlug(property.getSlug());
        response.setDistrict(property.getDistrict());
        response.setCategory(property.getCategory().name());
        response.setPropertyStatus(property.getPropertyStatus().name());
        response.setVerificationStage(property.getVerificationStage().name());
        response.setPrice(property.getPrice());
        response.setLandSize(property.getLandSize());
        return response;
    }

    @Transactional(readOnly = true)
    public PageResponse<PropertySummaryResponse> searchProperties(PropertySearchRequest request) {
        Pageable pageable = PageRequest.of(
                request.getPage(),
                request.getSize(),
                buildSort(request.getSortBy(), request.getSortDirection())
        );

        Page<Property> propertyPage = propertyRepository.findAll(
                PropertySpecification.search(request),
                pageable
        );

        PageResponse<PropertySummaryResponse> response = new PageResponse<>();
        response.setContent(
                propertyPage.getContent()
                        .stream()
                        .map(this::mapToSummaryResponse)
                        .toList()
        );
        response.setPage(propertyPage.getNumber());
        response.setSize(propertyPage.getSize());
        response.setTotalElements(propertyPage.getTotalElements());
        response.setTotalPages(propertyPage.getTotalPages());
        response.setFirst(propertyPage.isFirst());
        response.setLast(propertyPage.isLast());

        return response;
    }

    private Sort buildSort(String sortBy, String sortDirection) {
        String safeSortBy = resolveSortField(sortBy);
        Sort.Direction direction = "asc".equalsIgnoreCase(sortDirection)
                ? Sort.Direction.ASC
                : Sort.Direction.DESC;

        return Sort.by(direction, safeSortBy);
    }

    private String resolveSortField(String sortBy) {
        if (sortBy == null || sortBy.isBlank()) {
            return "createdAt";
        }

        return switch (sortBy) {
            case "price" -> "price";
            case "landSize" -> "landSize";
            case "title" -> "title";
            case "createdAt" -> "createdAt";
            case "updatedAt" -> "updatedAt";
            default -> "createdAt";
        };
    }

    @Transactional(readOnly = true)
    public List<PropertyAdminResponse> getPendingProperties() {
        return propertyRepository.findByPropertyStatus(PropertyStatus.PENDING_REVIEW)
                .stream()
                .map(this::mapToAdminResponse)
                .toList();
    }

    @Transactional
    public PropertyAdminResponse reviewProperty(Long propertyId, PropertyApprovalRequest request, Long adminId) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        String action = request.getAction().trim().toUpperCase();

        if ("APPROVE".equals(action)) {
            property.setPropertyStatus(PropertyStatus.AVAILABLE);
            property.setApprovedByAdminId(adminId);
        } else if ("REJECT".equals(action)) {
            property.setPropertyStatus(PropertyStatus.REJECTED);
            property.setApprovedByAdminId(adminId);
        } else {
            throw new BadRequestException("Invalid action. Supported actions: APPROVE, REJECT");
        }

        Property savedProperty = propertyRepository.save(property);
        return mapToAdminResponse(savedProperty);
    }

    @Transactional
    public PropertyAdminResponse updateVerificationStage(
            Long propertyId,
            PropertyVerificationUpdateRequest request,
            Long adminId
    ) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        property.setVerificationStage(request.getVerificationStage());
        property.setApprovedByAdminId(adminId);

        Property savedProperty = propertyRepository.save(property);
        return mapToAdminResponse(savedProperty);
    }

    @Transactional
    public PropertyAdminResponse updatePropertyStatus(
            Long propertyId,
            PropertyStatusUpdateRequest request,
            Long adminId
    ) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        validateStatusTransition(request.getPropertyStatus());

        property.setPropertyStatus(request.getPropertyStatus());
        property.setApprovedByAdminId(adminId);

        Property savedProperty = propertyRepository.save(property);
        return mapToAdminResponse(savedProperty);
    }

    private void validateStatusTransition(PropertyStatus status) {
        if (status == PropertyStatus.PENDING_REVIEW) {
            throw new BadRequestException("Admin cannot manually reset property to PENDING_REVIEW through this endpoint");
        }
    }

    public PropertyAdminResponse mapToAdminResponse(Property property) {
        PropertyAdminResponse response = new PropertyAdminResponse();
        response.setId(property.getId());
        response.setPropertyCode(property.getPropertyCode());
        response.setTitle(property.getTitle());
        response.setSlug(property.getSlug());
        response.setDistrict(property.getDistrict());
        response.setCategory(property.getCategory().name());
        response.setPropertyStatus(property.getPropertyStatus().name());
        response.setVerificationStage(property.getVerificationStage().name());
        response.setPrice(property.getPrice());
        response.setLandSize(property.getLandSize());
        response.setSurveyNumber(property.getSurveyNumber());
        response.setLayoutName(property.getLayoutName());
        response.setPlotNumber(property.getPlotNumber());
        response.setAgentId(property.getAgentId());
        response.setApprovedByAdminId(property.getApprovedByAdminId());
        response.setCreatedAt(property.getCreatedAt());
        response.setUpdatedAt(property.getUpdatedAt());
        return response;
    }
    @Transactional
    public PropertyMediaResponse addPropertyMedia(Long propertyId, PropertyMediaCreateRequest request, Long agentId) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        validatePropertyOwnership(property, agentId);
        validateMediaLimit(propertyId, request.getMediaType());

        if (request.isCoverImage()) {
            clearExistingCoverImage(propertyId);
        }

        PropertyMedia media = new PropertyMedia();
        media.setPropertyId(propertyId);
        media.setMediaType(request.getMediaType());
        media.setMediaUrl(request.getMediaUrl());
        media.setDisplayOrder(request.getDisplayOrder() == null ? 1 : request.getDisplayOrder());
        media.setCoverImage(request.isCoverImage());
        media.setActive(true);

        PropertyMedia savedMedia = propertyMediaRepository.save(media);
        return mapToMediaResponse(savedMedia);
    }

    @Transactional(readOnly = true)
    public List<PropertyMediaResponse> getPropertyMedia(Long propertyId) {
        propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        return propertyMediaRepository.findByPropertyIdAndActiveTrueOrderByDisplayOrderAscIdAsc(propertyId)
                .stream()
                .map(this::mapToMediaResponse)
                .toList();
    }

    @Transactional
    public PropertyMediaResponse updatePropertyMedia(
            Long propertyId,
            Long mediaId,
            PropertyMediaUpdateRequest request,
            Long agentId
    ) {
        Property property = propertyRepository.findById(propertyId)
                .orElseThrow(() -> new ResourceNotFoundException("Property not found"));

        validatePropertyOwnership(property, agentId);

        PropertyMedia media = propertyMediaRepository.findById(mediaId)
                .orElseThrow(() -> new ResourceNotFoundException("Property media not found"));

        if (!media.getPropertyId().equals(propertyId)) {
            throw new BadRequestException("Media does not belong to the given property");
        }

        if (request.getDisplayOrder() != null) {
            media.setDisplayOrder(request.getDisplayOrder());
        }

        if (request.getCoverImage() != null) {
            if (request.getCoverImage()) {
                clearExistingCoverImage(propertyId);
            }
            media.setCoverImage(request.getCoverImage());
        }

        if (request.getActive() != null) {
            media.setActive(request.getActive());
        }

        PropertyMedia savedMedia = propertyMediaRepository.save(media);
        return mapToMediaResponse(savedMedia);
    }

    private void validatePropertyOwnership(Property property, Long agentId) {
        if (!property.getAgentId().equals(agentId)) {
            throw new ForbiddenException("You do not have permission to modify media for this property");
        }
    }

    private void validateMediaLimit(Long propertyId, MediaType mediaType) {
        if (mediaType != MediaType.IMAGE) {
            return;
        }

        long existingCount = propertyMediaRepository.countByPropertyIdAndActiveTrue(propertyId);
        if (existingCount >= 12) {
            throw new BadRequestException("Maximum 12 active images are allowed per property");
        }
    }

    private void clearExistingCoverImage(Long propertyId) {
        propertyMediaRepository.findByPropertyIdAndCoverImageTrueAndActiveTrue(propertyId)
                .ifPresent(existingCover -> {
                    existingCover.setCoverImage(false);
                    propertyMediaRepository.save(existingCover);
                });
    }

    private PropertyMediaResponse mapToMediaResponse(PropertyMedia media) {
        PropertyMediaResponse response = new PropertyMediaResponse();
        response.setId(media.getId());
        response.setPropertyId(media.getPropertyId());
        response.setMediaType(media.getMediaType().name());
        response.setMediaUrl(media.getMediaUrl());
        response.setDisplayOrder(media.getDisplayOrder());
        response.setCoverImage(media.isCoverImage());
        response.setActive(media.isActive());
        response.setCreatedAt(media.getCreatedAt());
        response.setUpdatedAt(media.getUpdatedAt());
        return response;
    }
}
