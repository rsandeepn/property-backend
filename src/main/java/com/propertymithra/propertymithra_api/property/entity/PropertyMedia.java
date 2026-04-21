package com.propertymithra.propertymithra_api.property.entity;

import com.propertymithra.propertymithra_api.common.entity.AuditableEntity;
import com.propertymithra.propertymithra_api.common.enums.MediaType;
import jakarta.persistence.*;

@Entity
@Table(name = "property_media")
public class PropertyMedia extends AuditableEntity {

    @Column(nullable = false)
    private Long propertyId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private MediaType mediaType = MediaType.IMAGE;

    @Column(nullable = false, length = 500)
    private String mediaUrl;

    @Column(nullable = false)
    private Integer displayOrder = 1;

    @Column(nullable = false)
    private boolean coverImage = false;

    @Column(nullable = false)
    private boolean active = true;

    public Long getPropertyId() {
        return propertyId;
    }

    public void setPropertyId(Long propertyId) {
        this.propertyId = propertyId;
    }

    public MediaType getMediaType() {
        return mediaType;
    }

    public void setMediaType(MediaType mediaType) {
        this.mediaType = mediaType;
    }

    public String getMediaUrl() {
        return mediaUrl;
    }

    public void setMediaUrl(String mediaUrl) {
        this.mediaUrl = mediaUrl;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }

    public boolean isCoverImage() {
        return coverImage;
    }

    public void setCoverImage(boolean coverImage) {
        this.coverImage = coverImage;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
