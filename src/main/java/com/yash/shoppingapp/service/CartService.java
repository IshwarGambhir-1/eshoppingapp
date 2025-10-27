package com.yash.shoppingapp.service;

import com.yash.shoppingapp.model.CartItem;

import java.util.List;

public interface CartService {
    CartItem addToCart(Long userId, Long productId, Integer quantity);
    List<CartItem> getCartForUser(Long userId);
    void clearCart(Long userId);
}
