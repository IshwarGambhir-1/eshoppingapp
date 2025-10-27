package com.yash.shoppingapp.test;

import com.yash.shoppingapp.model.Category;
import com.yash.shoppingapp.model.Product;
import com.yash.shoppingapp.repository.ProductRepository;
import com.yash.shoppingapp.serviceimpl.ProductServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for ProductServiceImpl using Mockito.
 */
@ExtendWith(MockitoExtension.class)
public class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void createProduct_shouldSaveWithCategory() {
        Category category = Category.builder().id(1L).name("Books").build();
        Product input = Product.builder()
                .name("Clean Code")
                .description("Book")
                .price(399.0)
                .category(category)
                .build();

        Product saved = Product.builder()
                .id(1L)
                .name("Clean Code")
                .description("Book")
                .price(399.0)
                .category(category)
                .build();

        when(productRepository.save(any(Product.class))).thenReturn(saved);

        Product result = productService.create(input);

        assertEquals("Clean Code", result.getName());
        assertEquals("Books", result.getCategory().getName());
    }
}
