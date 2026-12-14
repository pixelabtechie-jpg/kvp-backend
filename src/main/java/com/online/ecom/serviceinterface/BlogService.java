package com.online.ecom.serviceinterface;

import java.util.List;
import java.util.UUID;

import com.online.ecom.dto.BlogDto;

public interface BlogService {
    BlogDto createBlog(BlogDto dto);
    BlogDto updateBlog(UUID id, BlogDto dto);
    BlogDto getBlogById(UUID id);
    BlogDto getBlogBySlug(String slug);
    List<BlogDto> getAllBlogs();
    void deleteBlog(UUID id);
}
