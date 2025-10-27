package com.yash.shoppingapp.controller;

import com.yash.shoppingapp.enums.OrderStatus;
import com.yash.shoppingapp.model.OrderEntity;
import com.yash.shoppingapp.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * Order endpoints.
 */
@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping("/checkout")
    public OrderEntity checkout(@RequestBody Map<String, Object> body) {
        Long userId = Long.valueOf(body.get("userId").toString());
        return orderService.checkout(userId);
    }

    @GetMapping("/user/{userId}")
    public List<OrderEntity> getUserOrders(@PathVariable Long userId) {
        return orderService.getOrdersForUser(userId);
    }

    @GetMapping("/all")
    public List<OrderEntity> allOrders(@RequestHeader(value = "X-ROLE", required = false) String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) throw new IllegalArgumentException("Admin role required");
        return orderService.listAll();
    }

    @PostMapping("/{orderId}/status")
    public ResponseEntity<OrderEntity> setStatus(@RequestHeader(value = "X-ROLE", required = false) String role,
                                                 @PathVariable Long orderId,
                                                 @RequestBody Map<String, String> body) {
        if (!"ADMIN".equalsIgnoreCase(role)) throw new IllegalArgumentException("Admin role required");
        OrderStatus status = OrderStatus.valueOf(body.get("status"));
        OrderEntity updated = orderService.setStatus(orderId, status);
        return ResponseEntity.ok(updated);
    }
}
