package com.yash.shoppingapp.serviceimpl;

import com.yash.shoppingapp.exception.NotFoundException;
import com.yash.shoppingapp.enums.OrderStatus;
import com.yash.shoppingapp.model.CartItem;
import com.yash.shoppingapp.model.OrderEntity;
import com.yash.shoppingapp.model.User;
import com.yash.shoppingapp.repository.CartItemRepository;
import com.yash.shoppingapp.repository.OrderRepository;
import com.yash.shoppingapp.repository.UserRepository;
import com.yash.shoppingapp.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Order service.
 */
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
    private final UserRepository userRepository;
    private final CartItemRepository cartItemRepository;
    private final OrderRepository orderRepository;

    @Override
    @Transactional
    public OrderEntity checkout(Long userId) {
        User user = userRepository.findById(userId).orElseThrow(() -> new NotFoundException("User not found"));
        List<CartItem> items = cartItemRepository.findByUser(user);
        double total = items.stream().mapToDouble(i -> i.getProduct().getPrice() * i.getQuantity()).sum();
        OrderEntity order = OrderEntity.builder()
                .user(user)
                .totalAmount(total)
                .createdAt(LocalDateTime.now())
                .status(OrderStatus.PENDING)
                .build();
        OrderEntity saved = orderRepository.save(order);
        cartItemRepository.deleteByUser(user);
        return saved;
    }

    @Override
    public List<OrderEntity> getOrdersForUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    @Override
    public List<OrderEntity> listAll() { return orderRepository.findAll(); }

    @Override
    @Transactional
    public OrderEntity setStatus(Long orderId, OrderStatus status) {
        OrderEntity order = orderRepository.findById(orderId).orElseThrow(() -> new NotFoundException("Order not found"));
        order.setStatus(status);
        return orderRepository.save(order);
    }

    @Override
    public OrderEntity getById(Long id) {
        return orderRepository.findById(id).orElseThrow(() -> new NotFoundException("Order not found"));
    }
}
