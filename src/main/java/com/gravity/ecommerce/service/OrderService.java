package com.gravity.ecommerce.service;

import com.gravity.ecommerce.model.Order;
import com.gravity.ecommerce.model.OrderItem;
import com.gravity.ecommerce.repository.OrderItemRepository;
import com.gravity.ecommerce.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    // Create order
    public Order createOrder(Order order) {
        return orderRepository.save(order);
    }

    // Create order with items atomically
    @Transactional
    public Order createOrderWithItems(Order order, List<OrderItem> items) {
        Order savedOrder = orderRepository.save(order);
        for (OrderItem item : items) {
            item.setOrder(savedOrder); // link order
            orderItemRepository.save(item);
        }
        return savedOrder;
    }

    // Read all orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Read order by ID
    public Optional<Order> getOrderById(Long id) {
        return orderRepository.findById(id);
    }

    // Update order
    public Optional<Order> updateOrder(Long id, Order updatedOrder) {
        return orderRepository.findById(id).map(order -> {
            if (updatedOrder.getCustomer() != null) {
                order.setCustomer(updatedOrder.getCustomer());
            }
            if (updatedOrder.getOrderDate() != null) {
                order.setOrderDate(updatedOrder.getOrderDate());
            }
            return orderRepository.save(order);
        });
    }


    // Delete order
    public boolean deleteOrder(Long id) {
        if (orderRepository.existsById(id)) {
            orderRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
