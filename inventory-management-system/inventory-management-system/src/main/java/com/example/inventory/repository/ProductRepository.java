package com.example.inventory.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.inventory.entity.Product;

// Repository interface for Product entity. Provides CRUD operations without writing SQL.
public interface ProductRepository extends JpaRepository<Product, Long> {
	//No code needed here. JpaRepository already provides: save(), findAll(), findById(), deleteById(), count(), etc.
}
