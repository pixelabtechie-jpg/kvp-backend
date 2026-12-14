package com.online.ecom.controller;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.online.ecom.dto.ApiResponse;
import com.online.ecom.dto.ChangePasswordDto;
import com.online.ecom.dto.UserDto;
import com.online.ecom.model.User;
import com.online.ecom.repository.UserRepository;
import com.online.ecom.security.TokenStoreService;
import com.online.ecom.serviceinterface.IUserService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@RestController
@RequestMapping("/api/user")
public class UserController {

	@Autowired
	private IUserService service;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private TokenStoreService tokenStoreService;
	
	@Autowired
	private UserRepository userRepo;

    
    @GetMapping("/{id}")
    public ApiResponse<UserDto> getUserById(@PathVariable UUID id) {
        try {
        	UserDto userDto = service.getById(id);
            if (userDto != null) {
                return new ApiResponse<>(HttpStatus.OK.value(), "success", "User details retrieved successfully", userDto);
            } else {
                return new ApiResponse<>(HttpStatus.NOT_FOUND.value(), "error", "User details not found", null);
            }
        } catch (Exception e) {
            return new ApiResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "error", "An error occurred while retrieving the User details", null);
        }
    }

  
    
    @PutMapping
    public ApiResponse<UserDto> updateUser(@RequestBody UserDto userDto) {
        try {
            UserDto updatedUser = service.update(userDto);
            if (updatedUser != null) {
                return new ApiResponse<>(HttpStatus.OK.value(), "success", "User updated successfully", updatedUser);
            } else {
                return new ApiResponse<>(HttpStatus.NOT_FOUND.value(), "error", "User not found", null);
            }
        } catch (Exception e) {
            return new ApiResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "error", "Error while updating user", null);
        }
    }

    
    @GetMapping("/user-exists")
    public ApiResponse<Boolean> checkExists(@RequestParam String userName) {
    	Boolean exists = service.checkExists(userName);
    	if(exists) {
    		return new ApiResponse<>(HttpStatus.NO_CONTENT.value(), "success", "User exists", true); 
    	}
    	else {
    		return new ApiResponse<>(HttpStatus.NOT_FOUND.value(), "error", "User does not exists", false);
    	}
    	
    }
    
    @PostMapping("/change-password")
	public String changePassword(@RequestBody ChangePasswordDto passwordChange) {
		return service.changePassword(passwordChange);
	}
    
// islogin check and logout    
    
    @GetMapping("/check-login")
    public String checkLoginStatus() {
        if (isUserLoggedIn()) {
            return "✅ User is logged in";
        } else {
            return "❌ User is NOT logged in";
        }
    }

    private boolean isUserLoggedIn() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        return authentication != null &&
               authentication.isAuthenticated() &&
               !(authentication instanceof AnonymousAuthenticationToken);
    }
    
    @PostMapping("/logout")
    public String logout(HttpServletRequest request, HttpServletResponse response) {
        // Invalidate session
        request.getSession().invalidate();

        // Clear the security context
        SecurityContextHolder.clearContext();

        return "User logged out successfully";
    }
    
    @GetMapping("/dashboard/landing")
    public Map<String, String> landing(@AuthenticationPrincipal OAuth2User user) {
        String email = user.getAttribute("email");
        String name = user.getAttribute("name");
        return Map.of("message", "Welcome!", "email", email, "name", name);
    }

	



	@PostMapping
	public ResponseEntity<ApiResponse<Object>> createUser(@RequestBody UserDto source, HttpServletRequest request) {
		Object result = service.createUser(source);
		if (result == null) {
			return ResponseEntity.status(HttpStatus.CONFLICT).body(
				new ApiResponse<>(HttpStatus.CONFLICT.value(), "error", "User already exists", null)
			);
		}
		return ResponseEntity.ok(
			new ApiResponse<>(HttpStatus.OK.value(), "success", "User created successfully", result)
		);
	}
	
	
	@GetMapping("/by-phone")
	public ResponseEntity<ApiResponse<User>> getUserByPhone(@RequestParam String phoneNumber) {
	    Optional<User> user = service.getUserByPhoneNumber(phoneNumber);

	    if (user.isPresent()) {
	        return ResponseEntity.ok(
	            new ApiResponse<>(200, "success", "User found", user.get())
	        );
	    } else {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
	            new ApiResponse<>(404, "error", "User not found", null)
	        );
	    }
	}

//	@PutMapping("/user/firebase-token")
//	public ResponseEntity<ApiResponse<Void>> updateFirebaseToken(@RequestBody FirebaseTokenDto dto) {
//	    User user = userRepo.findById(dto.getUserId())
//	        .orElseThrow(() -> new IllegalArgumentException("User not found"));
//	    user.setFirebaseToken(dto.getFirebaseToken());
//	    userRepo.save(user);
//	    return ResponseEntity.ok(new ApiResponse<>(200, "success", "Firebase token updated", null));
//	}


	
    
}
