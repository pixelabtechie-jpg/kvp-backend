package com.online.ecom.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.online.ecom.dto.ApiResponse;
import com.online.ecom.dto.UserDto;
import com.online.ecom.serviceinterface.IUserService;

import jakarta.servlet.http.HttpServletRequest;


@RestController
@RequestMapping("/admin/user")
public class AdminUserController {

	@Autowired
	private IUserService service;
    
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

    @GetMapping
    public ApiResponse<List<UserDto>> getAllUsers() {
        try {
            List<UserDto> user = service.getAll();
            return new ApiResponse<>(HttpStatus.OK.value(), "success", "User details retrieved successfully", user);
        } catch (Exception e) {
            return new ApiResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "error", "An error occurred while retrieving User details", null);
        }
    }
    
    @PutMapping
    public ApiResponse<UserDto> updateUser(@RequestBody UserDto userDto) {
        try {
        	UserDto updatedUser = service.update(userDto);
            if (updatedUser != null) {
                return new ApiResponse<>(HttpStatus.OK.value(), "success", "User details updated successfully", updatedUser);
            } else {
                return new ApiResponse<>(HttpStatus.NOT_FOUND.value(), "error", "User details not found", null);
            }
        } catch (Exception e) {
            return new ApiResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "error", "An error occurred while updating the User details", null);
        }
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteUser(@PathVariable UUID id) {
        try {
            boolean deleted = service.delete(id);
            if (deleted) {
                return new ApiResponse<>(HttpStatus.NO_CONTENT.value(), "success", "User details deleted successfully", null);
            } else {
                return new ApiResponse<>(HttpStatus.NOT_FOUND.value(), "error", "User details not found", null);
            }
        } catch (Exception e) {
            return new ApiResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "error", "An error occurred while deleting the User details", null);
        }
    }
    
//	@PostMapping("/local")
//	public Object createUser(@RequestBody UserDto source, HttpServletRequest request) {
//		Object token = null;
//		token = service.createUser(source);
//		return token;
//	} 
    
	@PostMapping("/common/local")
	public Object createUser(@RequestBody UserDto source, HttpServletRequest request) {
		Object token = null;
		token = service.createUser(source);
		return token;
	} 
	
//	@PostMapping("/local") 
//	public ResponseEntity<UserDto> createUser(@RequestBody UserDto source, HttpServletRequest request) 
//	{ UserDto createdUser = service.createUsers(source);
//	if (createdUser == null) { 
//		return
//	}
//	  ResponseEntity.status(HttpStatus.CONFLICT).build(); // User already exists }
//	  return ResponseEntity.status(HttpStatus.CREATED).body(createdUser); }

    
    @PostMapping("/admin")
   	public Object createAdmin(@RequestBody UserDto source, HttpServletRequest request) {
   		Object token = null;
   		token = service.createAdmin(source);
   		return token;
   	}
    
    @PutMapping("/disable-or-enable-active-user-status")
    public ApiResponse<Boolean> updateIsActiveStatusByUserId(
            @RequestParam("id") UUID id) {
        try {
            UserDto updated = service.updateIsActiveStatusById(id);
            if (updated != null) {
                return new ApiResponse<>(HttpStatus.OK.value(), "success",
                        "User active status updated successfully",updated.getIsActive());
            } else {
                return new ApiResponse<>(HttpStatus.NOT_FOUND.value(), "error",
                        "No user found for the given userId", null);
            }
        } catch (Exception e) {
            return new ApiResponse<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "error",
                    "An error occurred while updating active status for user", null);
        }
    }


}
