package com.gravity.ecommerce.service;

import com.gravity.ecommerce.dto.OrderDTO;
import com.gravity.ecommerce.dto.OrderItemDTO;
import com.gravity.ecommerce.exception.ResourceNotFoundException;
import com.gravity.ecommerce.model.Customer;
import com.gravity.ecommerce.model.Order;
import com.gravity.ecommerce.model.OrderItem;
import com.gravity.ecommerce.model.Product;
import com.gravity.ecommerce.repository.CustomerRepository;
import com.gravity.ecommerce.repository.OrderItemRepository;
import com.gravity.ecommerce.repository.OrderRepository;
import com.gravity.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private OrderItemRepository orderItemRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private ProductRepository productRepository;

    // Create order + items transactionally
    @Transactional
    public Order createOrder(OrderDTO dto) {
        // Validate customer
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + dto.getCustomerId()));

        // Create and save order
        Order order = new Order();
        order.setCustomer(customer);
        order.setOrderDate(LocalDate.now());
        final Order savedOrder = orderRepository.save(order); // final to use in lambda

        // Map DTO items to OrderItem entities
        List<OrderItem> items = dto.getItems().stream().map(itemDTO -> {
            Product product = productRepository.findById(itemDTO.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + itemDTO.getProductId()));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(savedOrder); // use final savedOrder here
            orderItem.setProduct(product);
            orderItem.setQuantity(itemDTO.getQuantity());
            return orderItem;
        }).collect(Collectors.toList());

        // Save all order items
        orderItemRepository.saveAll(items);
        savedOrder.setOrderItems(items);

        return savedOrder;
    }

    // Get all orders
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    // Get order by ID
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));
    }

    // Delete order
    @Transactional
    public void deleteOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));
        orderRepository.delete(order);
    }
}
