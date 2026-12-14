package com.online.ecom.serviceinterface;

import java.util.List;
import java.util.UUID;

import com.online.ecom.dto.TagDto;

public interface TagService {
    TagDto createTag(TagDto dto);
    TagDto updateTag(UUID id, TagDto dto);
    TagDto getTag(UUID id);
    List<TagDto> getAllTags();
    void deleteTag(UUID id);
}
