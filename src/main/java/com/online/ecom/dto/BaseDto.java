package com.online.ecom.dto;


import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

import com.online.ecom.model.Constants;

import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;

@MappedSuperclass
@Getter
@Setter
public class BaseDto implements Serializable, Constants {
		
	//private static final long serialVersionUID = APP_SERIAL_ID;
	
	private UUID id ;
	
	private Date lastUpdatedOn;
	
	private Date createdOn;
	
	private Boolean deleted;
	
	private Boolean isActive;
}
