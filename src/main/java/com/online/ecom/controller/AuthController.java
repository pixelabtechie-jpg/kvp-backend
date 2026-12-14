package com.online.ecom.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.online.ecom.dto.ApiResponse;
import com.online.ecom.repository.UserRepository;
import com.online.ecom.security.TokenStoreService;
import com.online.ecom.security.TokenStoreService.UserInfo;

@RestController

@RequestMapping("/admin/auth")

public class AuthController {

	@Autowired
	private TokenStoreService tokenStoreService;

	
	@Autowired
	private UserRepository userRepo;

	@PostMapping("/logout/{userId}")

	public ApiResponse<String> logout(@PathVariable String userId) {
		tokenStoreService.revokeToken(userId);
		return new ApiResponse<String>(200, "true", "Logout Sucessfull", userId);

	}

	@GetMapping("/active-users")

	public ResponseEntity<List<UserInfo>> getActiveUsers() {

		return ResponseEntity.ok(tokenStoreService.getActiveUsers());

	}

}
