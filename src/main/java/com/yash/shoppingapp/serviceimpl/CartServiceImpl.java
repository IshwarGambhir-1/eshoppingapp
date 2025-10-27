package com.yash.shoppingapp.serviceimpl;

import com.yash.shoppingapp.exception.NotFoundException;
import com.yash.shoppingapp.model.CartItem;
import com.yash.shoppingapp.model.Product;
import com.yash.shoppingapp.model.User;
import com.yash.shoppingapp.repository.CartItemRepository;
import com.yash.shoppingapp.repository.ProductRepository;
import com.yash.shoppingapp.repository.UserRepository;
import com.yash.shoppingapp.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Cart service.
 */
@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    @Override
    @Transactional
    public CartItem addToCart(Long userId, Long productId, Integer quantity) {
        User user = userRepository.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
        Product product = productRepository.findById(productId).orElseThrow(() -> new NotFoundException("Product not found"));
        CartItem item = CartItem.builder()
                .user(user)
                .product(product)
                .quantity(quantity == null ? 1 : quantity)
                .build();
        return cartItemRepository.save(item);
    }

    @Override
    public List<CartItem> getCartForUser(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
        return cartItemRepository.findByUser(user);
    }

    @Override
    @Transactional
    public void clearCart(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
        cartItemRepository.deleteByUser(user);
    }
}
