package com.yash.shoppingapp.repository;

import com.yash.shoppingapp.model.CartItem;
import com.yash.shoppingapp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * CartItem repository.
 */
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUser(User user);
    void deleteByUser(User user);
}
