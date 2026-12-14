package com.online.ecom.model;

import java.io.Serializable;

import java.sql.Types;
import java.util.Date;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.MappedSuperclass;
import lombok.Getter;
import lombok.Setter;
@MappedSuperclass
@Getter
@Setter
public class BaseEntity implements Serializable, Constants {
		
	private static final long serialVersionUID = APP_SERIAL_ID;

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@JdbcTypeCode(Types.VARCHAR)
    private UUID id;
	
	@CreationTimestamp
	private Date lastUpdatedOn;
	
	@CreationTimestamp
	private Date createdOn;
	
	@Column(name="deleted")
	private Boolean deleted = false;
	
	private Boolean isActive = true;
}
