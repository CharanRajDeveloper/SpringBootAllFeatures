package com.test.service;

import org.springframework.stereotype.Service;

import com.test.entity.Product;
import com.test.repository.ProductRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductService {

	private ProductRepository productRepository;
	private PaymentService paymentService;

	public Product createProduct(Product product) {
		return productRepository.save(product);
	}

	public Product updateProduct(Long id, Product product) {
		Product existingProduct = productRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Not Found product Id"));
		existingProduct.setProductName(product.getProductName());
		existingProduct.setPrice(product.getPrice());
		existingProduct.setDescription(product.getDescription());
		return productRepository.save(existingProduct);
	}

}
