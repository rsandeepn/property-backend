package com.propertymithra.propertymithra_api.blog.controller;

import com.propertymithra.propertymithra_api.blog.dto.response.BlogCardResponse;
import com.propertymithra.propertymithra_api.blog.dto.response.BlogDetailResponse;
import com.propertymithra.propertymithra_api.blog.service.BlogService;
import com.propertymithra.propertymithra_api.common.dto.ApiResponse;
import com.propertymithra.propertymithra_api.common.enums.BlogCategoryType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/public/blogs")
@RestController
public class PublicBlogController {

    private final BlogService blogService;

    public PublicBlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    @GetMapping
    public ApiResponse<List<BlogCardResponse>> getPublishedBlogs(
            @RequestParam(required = false) BlogCategoryType category,
            @RequestParam(defaultValue = "10") int limit
    ) {
        return ApiResponse.success(blogService.getPublishedBlogs(category, limit));
    }

    @GetMapping("/{slug}")
    public ApiResponse<BlogDetailResponse> getPublishedBlogBySlug(@PathVariable String slug) {
        return ApiResponse.success(blogService.getPublishedBlogBySlug(slug));
    }
}
