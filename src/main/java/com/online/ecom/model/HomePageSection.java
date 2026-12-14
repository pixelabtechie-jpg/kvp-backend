package com.online.ecom.model;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "home_page_sections")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class HomePageSection {
	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	private UUID id;

	@Column(nullable = false)
	private String title;

	@Column(length = 1000)
	private String description;

//    @Column(name = "product_id", nullable = false)
//    private UUID productId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "section_id", nullable = false)
    private Section section;  // ✅ dynamic section reference

	// ✅ Store product IDs directly 
	@ElementCollection @CollectionTable( name =
	 "home_page_section_products", joinColumns = @JoinColumn(name = "section_id")
	 ) @Column(name = "product_id") private List<UUID> productIds;
	
	private Integer displayOrder = 0;
	private Boolean isActive = true;

	@CreationTimestamp
	private LocalDateTime createdAt;
	@UpdateTimestamp
	private LocalDateTime updatedAt;
		
}
