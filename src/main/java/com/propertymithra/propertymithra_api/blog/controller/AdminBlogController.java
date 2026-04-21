package com.propertymithra.propertymithra_api.blog.controller;

import com.propertymithra.propertymithra_api.blog.dto.request.BlogCreateRequest;
import com.propertymithra.propertymithra_api.blog.dto.request.BlogUpdateRequest;
import com.propertymithra.propertymithra_api.blog.dto.response.BlogCardResponse;
import com.propertymithra.propertymithra_api.blog.dto.response.BlogDetailResponse;
import com.propertymithra.propertymithra_api.blog.service.BlogService;
import com.propertymithra.propertymithra_api.common.dto.ApiResponse;
import com.propertymithra.propertymithra_api.security.SecurityUtils;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/admin/blogs")
@RestController
public class AdminBlogController {

    private final BlogService blogService;

    public AdminBlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    @PostMapping
    public ApiResponse<Long> createBlogPost(@Valid @RequestBody BlogCreateRequest request) {
        Long adminId = SecurityUtils.getCurrentUserId();
        return ApiResponse.success(blogService.createBlogPost(request, adminId));
    }

    @PutMapping("/{blogId}")
    public ApiResponse<BlogDetailResponse> updateBlogPost(
            @PathVariable Long blogId,
            @RequestBody BlogUpdateRequest request
    ) {
        return ApiResponse.success(blogService.updateBlogPost(blogId, request));
    }

    @GetMapping
    public ApiResponse<List<BlogCardResponse>> getAllBlogsForAdmin() {
        return ApiResponse.success(blogService.getAllBlogsForAdmin());
    }

    @GetMapping("/{blogId}")
    public ApiResponse<BlogDetailResponse> getBlogByIdForAdmin(@PathVariable Long blogId) {
        return ApiResponse.success(blogService.getBlogByIdForAdmin(blogId));
    }
}