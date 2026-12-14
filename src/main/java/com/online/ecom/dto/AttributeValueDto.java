package com.online.ecom.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttributeValueDto {
	private UUID id;
	private UUID attributeId; // FK to Attribute
	private String attributeName; // optional for response
	private String value;
}
