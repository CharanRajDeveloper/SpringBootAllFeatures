package com.test.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.entity.Product;
import com.test.service.ProductService;
import com.test.validation.CreateGroup;
import com.test.validation.UpdateGroup;

@RestController
@RequestMapping("/products")
public class ProductController {

	@Autowired
	private ProductService productService;

	@PostMapping("/create")
	public Product createProduct(@Validated(CreateGroup.class) @RequestBody Product product) {
		return productService.createProduct(product);
	}

	@PutMapping("/update/{id}")
	public Product updateProduct(@PathVariable Long id, @Validated(UpdateGroup.class) @RequestBody Product product) {
		return productService.updateProduct(id, product);
	}

}
