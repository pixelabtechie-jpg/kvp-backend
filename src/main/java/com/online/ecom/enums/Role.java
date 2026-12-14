package com.online.ecom.enums;

public enum Role {

	ROLE_ADMIN, ROLE_STAFF, ROLE_BUSINESS, ROLE_USER, ROLE_SUPERADMIN, ROLE_SUPERVISOR, ROLE_SHOP, ROLE_LAB_USER,ROLE_LAB;

	public static Role fromString(String value) {
		Role role = null;
		for (Role r : Role.values()) {
			if (r.name().equalsIgnoreCase(value)) {
				role = r;
				break;
			}
		}
		return role;
	}

}
