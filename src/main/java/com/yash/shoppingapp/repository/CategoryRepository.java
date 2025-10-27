package com.yash.shoppingapp.repository;

import com.yash.shoppingapp.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Category repository.
 */
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
