package com.online.ecom.serviceinterface;

import java.util.List;
import java.util.UUID;

import com.online.ecom.dto.UserAddressDTO;

public interface UserAddressService {
    UserAddressDTO addAddress(UserAddressDTO dto);
    List<UserAddressDTO> getUserAddresses(UUID userId);
    UserAddressDTO setActiveAddress(UUID userId, String addressId);
    void deleteAddress(String addressId);
    UserAddressDTO updateAddress(String addressId, UserAddressDTO dto); // NEW
}
