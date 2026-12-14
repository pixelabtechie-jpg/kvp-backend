package com.online.ecom.serviceinterface;

import com.online.ecom.dto.AttributeValueDto;

import java.util.List;
import java.util.UUID;

public interface AttributeValueService {
    AttributeValueDto create(AttributeValueDto dto);
    AttributeValueDto update(UUID id, AttributeValueDto dto);
    void delete(UUID id);
    AttributeValueDto getById(UUID id);
    List<AttributeValueDto> getByAttribute(UUID attributeId);
}
