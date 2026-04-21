package com.propertymithra.propertymithra_api.property.repository;


import com.propertymithra.propertymithra_api.common.enums.PropertyStatus;
import com.propertymithra.propertymithra_api.property.entity.Property;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface PropertyRepository extends JpaRepository<Property, Long>, JpaSpecificationExecutor<Property> {

    Optional<Property> findBySlug(String slug);

    boolean existsBySlug(String slug);

    boolean existsBySurveyNumberAndLayoutNameAndPlotNumber(
            String surveyNumber,
            String layoutName,
            String plotNumber
    );

    List<Property> findByPropertyStatus(PropertyStatus propertyStatus);

    long countByPropertyStatus(PropertyStatus propertyStatus);

    List<Property> findByPropertyStatusOrderByCreatedAtDesc(PropertyStatus propertyStatus, Pageable pageable);
}
