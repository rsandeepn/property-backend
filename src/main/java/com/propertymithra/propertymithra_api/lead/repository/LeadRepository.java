package com.propertymithra.propertymithra_api.lead.repository;

import com.propertymithra.propertymithra_api.common.enums.LeadStatus;
import com.propertymithra.propertymithra_api.lead.entity.Lead;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface LeadRepository extends JpaRepository<Lead, Long> {

    boolean existsByPhoneAndPropertyIdAndCreatedAtAfter(
            String phone,
            Long propertyId,
            LocalDateTime createdAfter
    );

    List<Lead> findByAssignedAgentId(Long assignedAgentId);

    List<Lead> findByStatus(LeadStatus status);

    long countByStatus(LeadStatus status);

    List<Lead> findAllByOrderByCreatedAtDesc(Pageable pageable);
}
