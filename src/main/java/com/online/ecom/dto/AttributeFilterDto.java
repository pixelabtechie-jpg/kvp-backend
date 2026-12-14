package com.online.ecom.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
public class AttributeFilterDto 
{ private String attributeName; // e.g. "Color" 
private List<String> values; // e.g. ["Red", "Yellow"] }
}