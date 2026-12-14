package com.online.ecom.model;

import java.time.LocalDateTime;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "cart")
@Getter @Setter 
@AllArgsConstructor
@NoArgsConstructor 
public class Cart {
    @Id
    @GeneratedValue
    private UUID id;

//    @Column(nullable = false)
    private UUID userId;

//    @Column(nullable = false)
    private UUID productId;

    @Column(nullable = true)
    private UUID skuId; // optional, if product has variants

//    @Column(nullable = false)
    private Integer quantity;

    @Column(nullable = false)
    private Double price;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
