package com.online.ecom.model;

import java.util.UUID;

import com.google.auto.value.AutoValue.Builder;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
//@Table(name = "attribute_values")
@Table(
	    name = "attribute_values",
	    uniqueConstraints = {
	        @UniqueConstraint(columnNames = {"attribute_id", "value"})})
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Builder
public class AttributeValue {
    @Id
    @GeneratedValue
    private UUID id;

    @ManyToOne(optional = false)
    private Attribute attribute; // FK to Attribute (Color, Size)

    @Column(nullable = false)
    private String value; // e.g. "Red", "XL", "16GB"
}
