package com.yash.shoppingapp.test;

import com.yash.shoppingapp.model.Category;
import com.yash.shoppingapp.model.Product;
import com.yash.shoppingapp.repository.CategoryRepository;
import com.yash.shoppingapp.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Repository test for ProductRepository using MySQL with transactional rollback.
 */
@SpringBootTest
@Transactional
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void saveProduct_shouldPersistWithCategory() {
        Category category = Category.builder()
                .name("Books")
                .build();

        category = categoryRepository.save(category);

        Product product = Product.builder()
                .name("Spring in Action")
                .description("Comprehensive guide to Spring Framework")
                .price(499.0)
                .category(category)
                .build();

        Product saved = productRepository.save(product);

        assertNotNull(saved.getId());
        assertEquals("Books", saved.getCategory().getName());
        assertEquals("Spring in Action", saved.getName());
        assertEquals(499.0, saved.getPrice());
    }
}
