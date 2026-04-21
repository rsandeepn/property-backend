package com.propertymithra.propertymithra_api.property.dto.request;

import com.propertymithra.propertymithra_api.common.enums.PropertyCategory;
import com.propertymithra.propertymithra_api.common.enums.PropertyStatus;
import com.propertymithra.propertymithra_api.common.enums.VerificationStageType;

import java.math.BigDecimal;

public class PropertySearchRequest {

    private String district;
    private PropertyCategory category;
    private PropertyStatus propertyStatus;
    private VerificationStageType verificationStage;

    private BigDecimal minPrice;
    private BigDecimal maxPrice;

    private BigDecimal minLandSize;
    private BigDecimal maxLandSize;

    private String keyword;

    private Integer page = 0;
    private Integer size = 10;
    private String sortBy = "createdAt";
    private String sortDirection = "desc";

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public PropertyCategory getCategory() {
        return category;
    }

    public void setCategory(PropertyCategory category) {
        this.category = category;
    }

    public PropertyStatus getPropertyStatus() {
        return propertyStatus;
    }

    public void setPropertyStatus(PropertyStatus propertyStatus) {
        this.propertyStatus = propertyStatus;
    }

    public VerificationStageType getVerificationStage() {
        return verificationStage;
    }

    public void setVerificationStage(VerificationStageType verificationStage) {
        this.verificationStage = verificationStage;
    }

    public BigDecimal getMinPrice() {
        return minPrice;
    }

    public void setMinPrice(BigDecimal minPrice) {
        this.minPrice = minPrice;
    }

    public BigDecimal getMaxPrice() {
        return maxPrice;
    }

    public void setMaxPrice(BigDecimal maxPrice) {
        this.maxPrice = maxPrice;
    }

    public BigDecimal getMinLandSize() {
        return minLandSize;
    }

    public void setMinLandSize(BigDecimal minLandSize) {
        this.minLandSize = minLandSize;
    }

    public BigDecimal getMaxLandSize() {
        return maxLandSize;
    }

    public void setMaxLandSize(BigDecimal maxLandSize) {
        this.maxLandSize = maxLandSize;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public Integer getPage() {
        return page == null || page < 0 ? 0 : page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getSize() {
        if (size == null || size <= 0) {
            return 10;
        }
        return Math.min(size, 100);
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public String getSortBy() {
        return sortBy == null || sortBy.isBlank() ? "createdAt" : sortBy;
    }

    public void setSortBy(String sortBy) {
        this.sortBy = sortBy;
    }

    public String getSortDirection() {
        return sortDirection == null || sortDirection.isBlank() ? "desc" : sortDirection;
    }

    public void setSortDirection(String sortDirection) {
        this.sortDirection = sortDirection;
    }
}
