package com.online.ecom.model;

import java.util.List;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "skus")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Sku {
	@Id
	@GeneratedValue
	private UUID id;

	@Column(unique = true, nullable = false)
	private String skuCode;

	private Double price;
	private Integer stockQuantity;
	private String hexCode;

//	@ElementCollection
//	@CollectionTable(name = "sku_images", joinColumns = @JoinColumn(name = "sku_id"))
//	@Column(name = "image_url")
//	private List<String> images;

//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "product_id", nullable = false)
//	private Product product;

	// Link to attributes
	@OneToMany(mappedBy = "sku", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<SkuAttribute> attributes;
	
	//  Hybrid approach: keep both relationship and ID
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", insertable = false, updatable = false)
    private Product product;

    @Column(name = "product_id", nullable = false)
    private UUID productId;
}
