package com.online.ecom.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.online.ecom.dto.TagDto;
import com.online.ecom.model.Tag;
import com.online.ecom.repository.TagRepository;
import com.online.ecom.serviceinterface.TagService;

@Service
public class TagServiceImpl implements TagService {

    private final TagRepository repo;

    public TagServiceImpl(TagRepository repo) {
        this.repo = repo;
    }

    private Tag toEntity(TagDto dto) {
        Tag tag = new Tag();
        tag.setId(dto.getId());
        tag.setName(dto.getName());
        tag.setDescription(dto.getDescription());
        return tag;
    }

    private TagDto toDto(Tag entity) {
        return new TagDto(entity.getId(), entity.getName(), entity.getDescription());
    }

    @Override
    public TagDto createTag(TagDto dto) {
        if (repo.existsByName(dto.getName())) {
            throw new IllegalStateException("Tag already exists with name: " + dto.getName());
        }
        Tag saved = repo.save(toEntity(dto));
        return toDto(saved);
    }

    @Override
    public TagDto updateTag(UUID id, TagDto dto) {
        Tag existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Tag not found"));
        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        Tag updated = repo.save(existing);
        return toDto(updated);
    }

    @Override
    public TagDto getTag(UUID id) {
        Tag tag = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Tag not found"));
        return toDto(tag);
    }

    @Override
    public List<TagDto> getAllTags() {
        return repo.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteTag(UUID id) {
        repo.deleteById(id);
    }
}
