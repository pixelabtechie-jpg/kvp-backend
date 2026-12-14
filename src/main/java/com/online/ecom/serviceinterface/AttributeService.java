package com.online.ecom.serviceinterface;

import java.util.List;
import java.util.UUID;

import com.online.ecom.dto.AttributeDto;

public interface AttributeService {
    AttributeDto createAttribute(AttributeDto dto);
    List<AttributeDto> getAllAttributes();
    AttributeDto getAttributeById(UUID id);
    AttributeDto updateAttribute(UUID id, AttributeDto dto);
    void deleteAttribute(UUID id);
}
