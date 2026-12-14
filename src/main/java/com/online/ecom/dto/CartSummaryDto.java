package com.online.ecom.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class CartSummaryDto {
    private List<CartDto> items;
    private Double grandTotal;
}
