package com.online.ecom.model;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.online.ecom.enums.UserType;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "users") 
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class User extends BaseEntity  {

	private static final long serialVersionUID = APP_SERIAL_ID;

	@Column(name = "first_name")
	private String firstName;

	@Column(name = "last_name")
	private String lastName;

	@Column(name = "email", unique = true)
	private String email;

	@Column(name = "phone_number", unique = true)
	private String phoneNumber;

	@Enumerated(EnumType.STRING)
	private UserType userType;

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "user", fetch = FetchType.EAGER)
	private Set<UserRole> roles;

	@OneToMany(cascade = CascadeType.ALL, mappedBy = "user", fetch = FetchType.EAGER)
	private List<UserAuth> userAuths;

	private Date deletedOn;

	@Column(name = "gender")
	private String gender;

	@Column(name = "dob")
	private Date dateOfBirth;

	@Column(name = "phone_number2")
	private String phoneNumber2;

	@Column(name = "customer_id")
	private String customerId;

	@Column(name = "activation_token")
	private String activationToken;

	@Column(name = "activation_link_sent_on")
	private Date activationLinkSentOn;

	@Column(name = "source")
	private String source;

	@Column(name = "title")
	private String title;
	
	@Column(name = "user_name")
	private String username;
	
	@Column(name= "tenant_id")
	private UUID tenantId;
	
	@Column(name="whatsapp_number")
	private String whatsappNumber;
	
	@Column(length = 5000)
	private String description;
	
	@Column(name = "firebase_token")
	private String firebaseToken;

	// Store image as a URL or base64 string (recommended for APIs)
	@Column(name = "profile_image", columnDefinition = "TEXT")
	private String profileImage;

	
	public String getName() {
		if (firstName != null && lastName != null) {
			return firstName + " " + lastName;
		} else if (lastName != null) {
			return lastName;
		} else {
			return firstName;
		}
	}

	

}
