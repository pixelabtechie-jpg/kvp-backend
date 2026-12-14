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
import com.online.ecom.dto.UserAddressDTO;
import com.online.ecom.serviceinterface.UserAddressService;

@RestController
@RequestMapping("/api/addresses")
public class UserAddressController {

	private final UserAddressService service;

	public UserAddressController(UserAddressService service) {
		this.service = service;
	}

	@PostMapping
	public ResponseEntity<ApiResponse<UserAddressDTO>> addAddress(@RequestBody UserAddressDTO dto) {
		UserAddressDTO saved = service.addAddress(dto);
		return ResponseEntity.ok(new ApiResponse<>(200, "success", "Address added successfully", saved));
	}

	@GetMapping("/{userId}")
	public ResponseEntity<ApiResponse<List<UserAddressDTO>>> getUserAddresses(@PathVariable UUID userId) {
		List<UserAddressDTO> addresses = service.getUserAddresses(userId);
		return ResponseEntity.ok(new ApiResponse<>(200, "success", "Fetched addresses", addresses));
	}

	@PutMapping("/{userId}/active/{addressId}")
	public ResponseEntity<ApiResponse<UserAddressDTO>> setActiveAddress(@PathVariable UUID userId,
			@PathVariable String addressId) {
		UserAddressDTO active = service.setActiveAddress(userId, addressId);
		return ResponseEntity.ok(new ApiResponse<>(200, "success", "Active address updated", active));
	}

	@DeleteMapping("/{addressId}")
	public ResponseEntity<ApiResponse<Void>> deleteAddress(@PathVariable String addressId) {
		service.deleteAddress(addressId);
		return ResponseEntity.ok(new ApiResponse<>(200, "success", "Address deleted", null));
	}

	@PutMapping("/{addressId}")
	public ResponseEntity<ApiResponse<UserAddressDTO>> updateAddress(@PathVariable String addressId,
			@RequestBody UserAddressDTO dto) {
		UserAddressDTO updated = service.updateAddress(addressId, dto);
		return ResponseEntity.ok(new ApiResponse<>(200, "success", "Address updated successfully", updated));
	}
}
