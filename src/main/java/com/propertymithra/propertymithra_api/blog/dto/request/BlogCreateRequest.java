package com.propertymithra.propertymithra_api.blog.dto.request;

import com.propertymithra.propertymithra_api.common.enums.BlogCategoryType;
import com.propertymithra.propertymithra_api.common.enums.BlogStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BlogCreateRequest {

    @NotBlank
    private String title;

    @NotNull
    private BlogCategoryType category;

    @NotBlank
    private String content;

    private String excerpt;
    private String featuredImageUrl;
    private String metaTitle;
    private String metaDescription;
    private BlogStatus status = BlogStatus.DRAFT;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public BlogCategoryType getCategory() {
        return category;
    }

    public void setCategory(BlogCategoryType category) {
        this.category = category;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getExcerpt() {
        return excerpt;
    }

    public void setExcerpt(String excerpt) {
        this.excerpt = excerpt;
    }

    public String getFeaturedImageUrl() {
        return featuredImageUrl;
    }

    public void setFeaturedImageUrl(String featuredImageUrl) {
        this.featuredImageUrl = featuredImageUrl;
    }

    public String getMetaTitle() {
        return metaTitle;
    }

    public void setMetaTitle(String metaTitle) {
        this.metaTitle = metaTitle;
    }

    public String getMetaDescription() {
        return metaDescription;
    }

    public void setMetaDescription(String metaDescription) {
        this.metaDescription = metaDescription;
    }

    public BlogStatus getStatus() {
        return status;
    }

    public void setStatus(BlogStatus status) {
        this.status = status;
    }
}
