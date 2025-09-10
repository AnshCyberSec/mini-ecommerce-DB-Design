package com.gravity.ecommerce.service;

import com.gravity.ecommerce.model.OrderItem;
import com.gravity.ecommerce.repository.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    // Create
    public OrderItem createOrderItem(OrderItem item) {
        return orderItemRepository.save(item);
    }

    // Read all
    public List<OrderItem> getAllOrderItems() {
        return orderItemRepository.findAll();
    }

    // Read by ID
    public Optional<OrderItem> getOrderItemById(Long id) {
        return orderItemRepository.findById(id);
    }

    // Update
    public Optional<OrderItem> updateOrderItem(Long id, OrderItem updatedItem) {
        return orderItemRepository.findById(id).map(item -> {
            item.setOrder(updatedItem.getOrder());
            item.setProduct(updatedItem.getProduct());
            item.setQuantity(updatedItem.getQuantity());
            return orderItemRepository.save(item);
        });
    }

    // Delete
    public boolean deleteOrderItem(Long id) {
        if (orderItemRepository.existsById(id)) {
            orderItemRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
