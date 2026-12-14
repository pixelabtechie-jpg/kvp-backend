package com.online.ecom.dto;

import java.util.UUID;

import com.online.ecom.enums.AddressType;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserAddressDTO {
    private String id;
    private UUID userId;
    private AddressType addressType;
    private String street;
    private String city;
    private String state;
    private String country;
    private String postalCode;
    private boolean active;
}
