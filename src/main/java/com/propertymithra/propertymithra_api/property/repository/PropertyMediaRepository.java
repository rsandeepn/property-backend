package com.propertymithra.propertymithra_api.property.repository;

import com.propertymithra.propertymithra_api.property.entity.PropertyMedia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PropertyMediaRepository extends JpaRepository<PropertyMedia, Long> {

    List<PropertyMedia> findByPropertyIdAndActiveTrueOrderByDisplayOrderAscIdAsc(Long propertyId);

    Optional<PropertyMedia> findByPropertyIdAndCoverImageTrueAndActiveTrue(Long propertyId);

    long countByPropertyIdAndActiveTrue(Long propertyId);

    boolean existsByPropertyIdAndCoverImageTrueAndActiveTrue(Long propertyId);
}
