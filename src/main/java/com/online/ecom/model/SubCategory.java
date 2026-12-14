package com.online.ecom.model;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.Column;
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
@Table(name = "subcategories")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class SubCategory {
    @Id
    @GeneratedValue
    private UUID id;

    private String name;
    private String description;

    //  Raw FK field
    @Column(name = "category_id", nullable = false)
    private UUID categoryId;

    //  Relationship (read-only, for navigation)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", insertable = false, updatable = false)
    private Category category;
    
    @Column(name = "parent_subcategory_id")
    private UUID parentSubCategoryId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_subcategory_id", insertable = false, updatable = false)
    private SubCategory parentSubCategory;

    @OneToMany(mappedBy = "parentSubCategory", fetch = FetchType.LAZY)
    private List<SubCategory> children = new ArrayList<>();

    
}
