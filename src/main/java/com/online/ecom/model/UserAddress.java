package com.online.ecom.model;

import java.util.UUID;

import com.online.ecom.enums.AddressType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "user_addresses")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserAddress {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

//    @Column(nullable = false)
    private UUID userId; // link to User entity

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AddressType addressType;

//    @Column(nullable = false)
    private String street;

    private String city;
    private String state;
    private String country;
    private String postalCode;

//    @Column(nullable = false)
    private boolean active; // true = delivery address

    // getters and setters
}
