package com.gravity.ecommerce.service;

import com.gravity.ecommerce.dto.OrderItemDTO;
import com.gravity.ecommerce.exception.ResourceNotFoundException;
import com.gravity.ecommerce.model.Order;
import com.gravity.ecommerce.model.OrderItem;
import com.gravity.ecommerce.model.Product;
import com.gravity.ecommerce.repository.OrderItemRepository;
import com.gravity.ecommerce.repository.OrderRepository;
import com.gravity.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderItemService {

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    // Create OrderItem from DTO
    public OrderItem createOrderItem(OrderItemDTO dto, Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + orderId));

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + dto.getProductId()));

        OrderItem item = new OrderItem();
        item.setOrder(order);
        item.setProduct(product);
        item.setQuantity(dto.getQuantity());

        return orderItemRepository.save(item);
    }

    // Read all
    public List<OrderItem> getAllOrderItems() {
        return orderItemRepository.findAll();
    }

    // Read by ID
    public OrderItem getOrderItemById(Long id) {
        return orderItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("OrderItem not found with ID: " + id));
    }

    // Update
    public OrderItem updateOrderItem(Long id, OrderItemDTO dto) {
        OrderItem existing = orderItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("OrderItem not found with ID: " + id));

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + dto.getProductId()));

        existing.setProduct(product);
        existing.setQuantity(dto.getQuantity());
        return orderItemRepository.save(existing);
    }

    // Delete
    public void deleteOrderItem(Long id) {
        OrderItem existing = orderItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("OrderItem not found with ID: " + id));
        orderItemRepository.delete(existing);
    }
}
