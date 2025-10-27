package com.yash.shoppingapp.test;

import com.yash.shoppingapp.enums.Role;
import com.yash.shoppingapp.model.CartItem;
import com.yash.shoppingapp.model.Product;
import com.yash.shoppingapp.model.User;
import com.yash.shoppingapp.repository.CartItemRepository;
import com.yash.shoppingapp.repository.ProductRepository;
import com.yash.shoppingapp.repository.UserRepository;
import com.yash.shoppingapp.serviceimpl.CartServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for CartServiceImpl.
 * Verifies cart item creation logic and repository interactions.
 */
@ExtendWith(MockitoExtension.class)
public class CartServiceImplTest {

    @Mock
    private CartItemRepository cartItemRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private CartServiceImpl cartService;

    @Test
    void addToCart_shouldCreateCartItem() {
        User user = User.builder()
                .id(1L)
                .username("bob")
                .email("bob@example.com")
                .password("pass")
                .role(Role.USER)
                .build();

        Product product = Product.builder()
                .id(2L)
                .name("Book")
                .description("desc")
                .price(100.0)
                .build();

        CartItem saved = CartItem.builder()
                .id(10L)
                .user(user)
                .product(product)
                .quantity(2)
                .build();

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(productRepository.findById(2L)).thenReturn(Optional.of(product));
        when(cartItemRepository.save(any(CartItem.class))).thenReturn(saved);

        CartItem result = cartService.addToCart(1L, 2L, 2);

        assertEquals(2, result.getQuantity());
        assertEquals("Book", result.getProduct().getName());
        assertEquals("bob", result.getUser().getUsername());
        verify(cartItemRepository).save(any(CartItem.class));
    }
}
