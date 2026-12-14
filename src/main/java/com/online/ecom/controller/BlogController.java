package com.online.ecom.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.online.ecom.dto.ApiResponse;
import com.online.ecom.dto.BlogDto;
import com.online.ecom.serviceinterface.BlogService;

@RestController
@RequestMapping("/api/blogs")
public class BlogController {

    private final BlogService service;

    public BlogController(BlogService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<BlogDto>> createBlog(@RequestBody BlogDto dto) {
        BlogDto created = service.createBlog(dto);
        return ResponseEntity.ok(new ApiResponse<>(201, "SUCCESS", "Blog created successfully", created));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BlogDto>> updateBlog(@PathVariable UUID id, @RequestBody BlogDto dto) {
        BlogDto updated = service.updateBlog(id, dto);
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "Blog updated successfully", updated));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BlogDto>> getBlogById(@PathVariable UUID id) {
        BlogDto blog = service.getBlogById(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "Blog fetched successfully", blog));
    }

    @GetMapping("/slug/{slug}")
    public ResponseEntity<ApiResponse<BlogDto>> getBlogBySlug(@PathVariable String slug) {
        BlogDto blog = service.getBlogBySlug(slug);
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "Blog fetched successfully", blog));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<BlogDto>>> getAllBlogs() {
        List<BlogDto> blogs = service.getAllBlogs();
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "Blogs fetched successfully", blogs));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteBlog(@PathVariable UUID id) {
        service.deleteBlog(id);
        return ResponseEntity.ok(new ApiResponse<>(200, "SUCCESS", "Blog deleted successfully", null));
    }
}
