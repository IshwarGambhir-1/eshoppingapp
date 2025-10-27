package com.yash.shoppingapp.test;

import com.yash.shoppingapp.enums.OrderStatus;
import com.yash.shoppingapp.enums.Role;
import com.yash.shoppingapp.model.*;
import com.yash.shoppingapp.repository.CartItemRepository;
import com.yash.shoppingapp.repository.OrderRepository;
import com.yash.shoppingapp.repository.UserRepository;
import com.yash.shoppingapp.serviceimpl.OrderServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for OrderServiceImpl.
 * Verifies order creation logic during checkout.
 */
@ExtendWith(MockitoExtension.class)
public class OrderServiceImplTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private CartItemRepository cartItemRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private OrderServiceImpl orderService;

    @Test
    void checkout_shouldCreateOrderAndClearCart() {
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

        CartItem item = CartItem.builder()
                .id(10L)
                .user(user)
                .product(product)
                .quantity(2)
                .build();

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(cartItemRepository.findByUser(user)).thenReturn(List.of(item));
        when(orderRepository.save(any(OrderEntity.class))).thenAnswer(invocation -> invocation.getArgument(0));

        OrderEntity result = orderService.checkout(1L);

        assertEquals(200.0, result.getTotalAmount());
        assertEquals(OrderStatus.PENDING, result.getStatus());
        assertEquals(1L, result.getUser().getId());

        verify(orderRepository).save(any(OrderEntity.class));
        verify(cartItemRepository).deleteByUser(user); // ✅ matches service logic
    }
}
