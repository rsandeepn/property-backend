package com.propertymithra.propertymithra_api.blog.service;

import com.propertymithra.propertymithra_api.blog.dto.request.BlogCreateRequest;
import com.propertymithra.propertymithra_api.blog.dto.request.BlogUpdateRequest;
import com.propertymithra.propertymithra_api.blog.dto.response.BlogCardResponse;
import com.propertymithra.propertymithra_api.blog.dto.response.BlogDetailResponse;
import com.propertymithra.propertymithra_api.blog.entity.BlogPost;
import com.propertymithra.propertymithra_api.blog.repository.BlogPostRepository;
import com.propertymithra.propertymithra_api.common.enums.BlogCategoryType;
import com.propertymithra.propertymithra_api.common.enums.BlogStatus;
import com.propertymithra.propertymithra_api.common.exception.ResourceNotFoundException;
import com.propertymithra.propertymithra_api.common.util.SlugUtil;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.util.List;

@Service
public class BlogService {

    private final BlogPostRepository blogPostRepository;

    public BlogService(BlogPostRepository blogPostRepository) {
        this.blogPostRepository = blogPostRepository;
    }

    @Transactional
    public Long createBlogPost(BlogCreateRequest request, Long adminId) {
        BlogPost blogPost = new BlogPost();
        blogPost.setTitle(request.getTitle());
        blogPost.setSlug(generateUniqueSlug(request.getTitle()));
        blogPost.setCategory(request.getCategory());
        blogPost.setContent(request.getContent());
        blogPost.setExcerpt(request.getExcerpt());
        blogPost.setFeaturedImageUrl(request.getFeaturedImageUrl());
        blogPost.setMetaTitle(request.getMetaTitle());
        blogPost.setMetaDescription(request.getMetaDescription());
        blogPost.setStatus(request.getStatus());
        blogPost.setCreatedByAdminId(adminId);

        if (request.getStatus() == BlogStatus.PUBLISHED) {
            blogPost.setPublishedAt(LocalDateTime.now());
        }

        return blogPostRepository.save(blogPost).getId();
    }

    @Transactional
    public BlogDetailResponse updateBlogPost(Long blogId, BlogUpdateRequest request) {
        BlogPost blogPost = blogPostRepository.findById(blogId)
                .orElseThrow(() -> new ResourceNotFoundException("Blog post not found"));

        if (request.getTitle() != null && !request.getTitle().isBlank()) {
            blogPost.setTitle(request.getTitle().trim());
        }

        if (request.getCategory() != null) {
            blogPost.setCategory(request.getCategory());
        }

        if (request.getContent() != null) {
            blogPost.setContent(request.getContent());
        }

        if (request.getExcerpt() != null) {
            blogPost.setExcerpt(request.getExcerpt());
        }

        if (request.getFeaturedImageUrl() != null) {
            blogPost.setFeaturedImageUrl(request.getFeaturedImageUrl());
        }

        if (request.getMetaTitle() != null) {
            blogPost.setMetaTitle(request.getMetaTitle());
        }

        if (request.getMetaDescription() != null) {
            blogPost.setMetaDescription(request.getMetaDescription());
        }

        if (request.getStatus() != null) {
            blogPost.setStatus(request.getStatus());

            if (request.getStatus() == BlogStatus.PUBLISHED && blogPost.getPublishedAt() == null) {
                blogPost.setPublishedAt(LocalDateTime.now());
            }
        }

        return mapToDetailResponse(blogPostRepository.save(blogPost));
    }

    @Transactional(readOnly = true)
    public BlogDetailResponse getPublishedBlogBySlug(String slug) {
        BlogPost blogPost = blogPostRepository.findBySlug(slug)
                .filter(post -> post.getStatus() == BlogStatus.PUBLISHED)
                .orElseThrow(() -> new ResourceNotFoundException("Published blog post not found"));

        return mapToDetailResponse(blogPost);
    }

    @Transactional(readOnly = true)
    public List<BlogCardResponse> getPublishedBlogs(BlogCategoryType category, int limit) {
        int safeLimit = limit <= 0 ? 10 : Math.min(limit, 50);

        List<BlogPost> posts;
        if (category == null) {
            posts = blogPostRepository.findByStatusOrderByCreatedAtDesc(
                    BlogStatus.PUBLISHED,
                    PageRequest.of(0, safeLimit)
            );
        } else {
            posts = blogPostRepository.findByStatusAndCategoryOrderByPublishedAtDesc(
                    BlogStatus.PUBLISHED,
                    category,
                    PageRequest.of(0, safeLimit)
            );
        }

        return posts.stream()
                .map(this::mapToCardResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<BlogCardResponse> getAllBlogsForAdmin() {
        return blogPostRepository.findAll()
                .stream()
                .sorted((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt()))
                .map(this::mapToCardResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public BlogDetailResponse getBlogByIdForAdmin(Long blogId) {
        BlogPost blogPost = blogPostRepository.findById(blogId)
                .orElseThrow(() -> new ResourceNotFoundException("Blog post not found"));

        return mapToDetailResponse(blogPost);
    }

    private String generateUniqueSlug(String title) {
        String baseSlug = SlugUtil.toSlug(title);
        String finalSlug = baseSlug;
        int counter = 1;

        while (blogPostRepository.existsBySlug(finalSlug)) {
            finalSlug = baseSlug + "-" + counter;
            counter++;
        }

        return finalSlug;
    }

    private BlogCardResponse mapToCardResponse(BlogPost blogPost) {
        BlogCardResponse response = new BlogCardResponse();
        response.setId(blogPost.getId());
        response.setTitle(blogPost.getTitle());
        response.setSlug(blogPost.getSlug());
        response.setCategory(blogPost.getCategory().name());
        response.setExcerpt(blogPost.getExcerpt());
        response.setFeaturedImageUrl(blogPost.getFeaturedImageUrl());
        response.setStatus(blogPost.getStatus().name());
        response.setPublishedAt(blogPost.getPublishedAt());
        response.setCreatedAt(blogPost.getCreatedAt());
        return response;
    }

    private BlogDetailResponse mapToDetailResponse(BlogPost blogPost) {
        BlogDetailResponse response = new BlogDetailResponse();
        response.setId(blogPost.getId());
        response.setTitle(blogPost.getTitle());
        response.setSlug(blogPost.getSlug());
        response.setCategory(blogPost.getCategory().name());
        response.setContent(blogPost.getContent());
        response.setExcerpt(blogPost.getExcerpt());
        response.setFeaturedImageUrl(blogPost.getFeaturedImageUrl());
        response.setMetaTitle(blogPost.getMetaTitle());
        response.setMetaDescription(blogPost.getMetaDescription());
        response.setStatus(blogPost.getStatus().name());
        response.setPublishedAt(blogPost.getPublishedAt());
        response.setCreatedAt(blogPost.getCreatedAt());
        response.setUpdatedAt(blogPost.getUpdatedAt());
        response.setCreatedByAdminId(blogPost.getCreatedByAdminId());
        return response;
    }
}
