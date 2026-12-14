package com.online.ecom.dto;
import java.util.UUID;

import lombok.Getter;
import lombok.Setter;
@Getter
@Setter
public class ChangePasswordDto {
	
	private UUID userId;
	
	private String confirmPassword;
	
	private String newPassword;
	
}