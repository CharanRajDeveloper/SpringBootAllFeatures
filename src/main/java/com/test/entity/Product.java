package com.test.entity;

import com.test.validation.CreateGroup;
import com.test.validation.UpdateGroup;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long productId;

	@NotBlank(groups = { CreateGroup.class, UpdateGroup.class })
	private String productName;

	@NotNull(groups = { CreateGroup.class, UpdateGroup.class })
	@Positive(groups = { CreateGroup.class, UpdateGroup.class })
	private Double price;
	
	@NotBlank(groups = UpdateGroup.class)
	private String description;
}