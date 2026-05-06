package com.example.foodorder.service;

import com.example.foodorder.entity.Order;
import com.example.foodorder.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    public Order saveOrder(Order order) {
        return repo.save(order);
    }

    public List<Order> getAllOrders() {
        return repo.findAll();
    }

    public Order getOrderById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Order updateOrder(Long id, Order order) {
        order.setId(id);
        return repo.save(order);
    }

    public void deleteOrder(Long id) {
        repo.deleteById(id);
    }
}