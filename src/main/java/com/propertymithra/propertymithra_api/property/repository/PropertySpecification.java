package com.propertymithra.propertymithra_api.property.repository;

import com.propertymithra.propertymithra_api.property.dto.request.PropertySearchRequest;
import com.propertymithra.propertymithra_api.property.entity.Property;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public final class PropertySpecification {

    private PropertySpecification() {
    }

    public static Specification<Property> search(PropertySearchRequest request) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (request.getDistrict() != null && !request.getDistrict().isBlank()) {
                predicates.add(
                        cb.equal(
                                cb.lower(root.get("district")),
                                request.getDistrict().trim().toLowerCase()
                        )
                );
            }

            if (request.getCategory() != null) {
                predicates.add(cb.equal(root.get("category"), request.getCategory()));
            }

            if (request.getPropertyStatus() != null) {
                predicates.add(cb.equal(root.get("propertyStatus"), request.getPropertyStatus()));
            }

            if (request.getVerificationStage() != null) {
                predicates.add(cb.equal(root.get("verificationStage"), request.getVerificationStage()));
            }

            if (request.getMinPrice() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("price"), request.getMinPrice()));
            }

            if (request.getMaxPrice() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), request.getMaxPrice()));
            }

            if (request.getMinLandSize() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("landSize"), request.getMinLandSize()));
            }

            if (request.getMaxLandSize() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("landSize"), request.getMaxLandSize()));
            }

            if (request.getKeyword() != null && !request.getKeyword().isBlank()) {
                String pattern = "%" + request.getKeyword().trim().toLowerCase() + "%";

                predicates.add(
                        cb.or(
                                cb.like(cb.lower(root.get("title")), pattern),
                                cb.like(cb.lower(root.get("description")), pattern),
                                cb.like(cb.lower(root.get("layoutName")), pattern),
                                cb.like(cb.lower(root.get("plotNumber")), pattern),
                                cb.like(cb.lower(root.get("surveyNumber")), pattern)
                        )
                );
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}