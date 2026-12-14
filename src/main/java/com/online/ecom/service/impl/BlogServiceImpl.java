package com.online.ecom.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.online.ecom.dto.BlogDto;
import com.online.ecom.model.Blog;
import com.online.ecom.repository.BlogRepository;
import com.online.ecom.serviceinterface.BlogService;

@Service
public class BlogServiceImpl implements BlogService {

    private final BlogRepository repo;

    public BlogServiceImpl(BlogRepository repo) {
        this.repo = repo;
    }

    private BlogDto toDto(Blog entity) {
        BlogDto dto = new BlogDto();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    private Blog toEntity(BlogDto dto) {
        Blog entity = new Blog();
        BeanUtils.copyProperties(dto, entity);
        return entity;
    }

    @Override
    public BlogDto createBlog(BlogDto dto) {
        Blog entity = toEntity(dto);
        entity.setPublishDate(LocalDateTime.now());
        Blog saved = repo.save(entity);
        return toDto(saved);
    }

    @Override
    public BlogDto updateBlog(UUID id, BlogDto dto) {
        Blog entity = repo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Blog not found"));
        BeanUtils.copyProperties(dto, entity, "id");
        Blog updated = repo.save(entity);
        return toDto(updated);
    }

    @Override
    public BlogDto getBlogById(UUID id) {
        return repo.findById(id).map(this::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Blog not found"));
    }

    @Override
    public BlogDto getBlogBySlug(String slug) {
        return repo.findBySlug(slug).map(this::toDto)
                .orElseThrow(() -> new IllegalArgumentException("Blog not found"));
    }

    @Override
    public List<BlogDto> getAllBlogs() {
        return repo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public void deleteBlog(UUID id) {
        repo.deleteById(id);
    }
}
