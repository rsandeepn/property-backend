package com.propertymithra.propertymithra_api.blog.repository;

import com.propertymithra.propertymithra_api.blog.entity.BlogPost;
import com.propertymithra.propertymithra_api.common.enums.BlogCategoryType;
import com.propertymithra.propertymithra_api.common.enums.BlogStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BlogPostRepository extends JpaRepository<BlogPost, Long> {

    Optional<BlogPost> findBySlug(String slug);

    boolean existsBySlug(String slug);

    List<BlogPost> findByStatusOrderByPublishedAtDesc(BlogStatus status);

    List<BlogPost> findByStatusAndCategoryOrderByPublishedAtDesc(
            BlogStatus status,
            BlogCategoryType category
    );

    List<BlogPost> findByStatusOrderByCreatedAtDesc(BlogStatus status, Pageable pageable);

    List<BlogPost> findByStatusAndCategoryOrderByPublishedAtDesc(
            BlogStatus status,
            BlogCategoryType category,
            Pageable pageable
    );
}
