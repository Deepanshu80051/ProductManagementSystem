package com.example.inventory.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.inventory.entity.Product;
import com.example.inventory.repository.ProductRepository;

@Service
public class ProductService {

	private final ProductRepository productRepository;

	public ProductService(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	public Product saveProduct(Product product) {
		return productRepository.save(product);
	}

	public List<Product> getAllProducts() {
		return productRepository.findAll();
	}

	public Optional<Product> getProductById(Long id) {
		return productRepository.findById(id);
	}

	public void deleteProductById(Long id) {
		productRepository.deleteById(id);
	}

	public double calculateTotalInventoryValue() {
		double total = 0.0;

		List<Product> products = productRepository.findAll();
		for (Product product : products) {
			total += product.getProductPrice() * product.getProductQuantity();
		}

		return total;
	}
}
