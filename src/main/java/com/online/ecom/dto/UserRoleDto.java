package com.online.ecom.dto;

import java.util.UUID;

import com.online.ecom.enums.Role;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class UserRoleDto extends BaseDto {

	private Role role;
	private UUID user_id;

	public UserRoleDto(Role role, UUID user_id) {
		this.role = role;
		this.user_id = user_id;
	}
}
