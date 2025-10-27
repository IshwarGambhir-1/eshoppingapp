package com.yash.shoppingapp.service;

import com.yash.shoppingapp.enums.OrderStatus;
import com.yash.shoppingapp.model.OrderEntity;

import java.util.List;

public interface OrderService {
    OrderEntity checkout(Long userId);
    List<OrderEntity> getOrdersForUser(Long userId);
    List<OrderEntity> listAll();
    OrderEntity setStatus(Long orderId, OrderStatus status);
    OrderEntity getById(Long id);
}
