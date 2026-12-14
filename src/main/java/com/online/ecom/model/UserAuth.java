package com.online.ecom.model;


import com.online.ecom.enums.AuthProvider;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Table(name = "user_auth")
@Setter
@Getter
public class UserAuth extends BaseEntity {

	/**
	 * 
	 */
	private static final long serialVersionUID = APP_SERIAL_ID;
	
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="user_id")
	private User user;
	
	private String password;
	
	private boolean active = true;
	
	private boolean resetRequested = false;
	
	private String tempPassword;
	
	private AuthProvider authProvider;
	
	private String authProviderId;
	
}



