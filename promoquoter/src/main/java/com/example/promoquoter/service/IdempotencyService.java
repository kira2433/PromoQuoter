package com.example.promoquoter.service;

import com.example.promoquoter.domain.Order;
import com.example.promoquoter.repository.OrderRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class IdempotencyService {
    private final OrderRepository orderRepository;
    
    public IdempotencyService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }
    
    public Optional<Order> findOrderByKey(String idempotencyKey) {
        if (idempotencyKey == null || idempotencyKey.isBlank()) {
            return Optional.empty();
        }
        return orderRepository.findByIdempotencyKey(idempotencyKey);
    }
    
    public void saveOrderWithKey(Order order, String idempotencyKey) {
        order.setIdempotencyKey(idempotencyKey);
        orderRepository.save(order);
    }
}