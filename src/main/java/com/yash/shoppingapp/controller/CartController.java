package com.yash.shoppingapp.controller;

import com.yash.shoppingapp.model.CartItem;
import com.yash.shoppingapp.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Cart endpoints.
 */
@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<CartItem> addToCart(@RequestBody CartAddRequest req) {
        CartItem item = cartService.addToCart(req.getUserId(), req.getProductId(), req.getQuantity());
        return ResponseEntity.ok(item);
    }

    @GetMapping("/{userId}")
    public List<CartItem> viewCart(@PathVariable Long userId) { return cartService.getCartForUser(userId); }

    @DeleteMapping("/clear/{userId}")
    public ResponseEntity<Void> clearCart(@PathVariable Long userId) {
        cartService.clearCart(userId);
        return ResponseEntity.ok().build();
    }

    public static class CartAddRequest {
        private Long userId;
        private Long productId;
        private Integer quantity;

        public Long getUserId() { return userId; }
        public void setUserId(Long userId) { this.userId = userId; }
        public Long getProductId() { return productId; }
        public void setProductId(Long productId) { this.productId = productId; }
        public Integer getQuantity() { return quantity; }
        public void setQuantity(Integer quantity) { this.quantity = quantity; }
    }
}
