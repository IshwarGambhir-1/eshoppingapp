package com.yash.shoppingapp.repository;

import com.yash.shoppingapp.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Product repository.
 */
public interface ProductRepository extends JpaRepository<Product, Long> {
}
