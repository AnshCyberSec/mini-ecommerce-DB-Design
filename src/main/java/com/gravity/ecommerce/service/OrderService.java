package com.gravity.ecommerce.service;

import com.gravity.ecommerce.dto.OrderDTO;
import com.gravity.ecommerce.exception.ResourceNotFoundException;
import com.gravity.ecommerce.mapper.OrderMapper;
import com.gravity.ecommerce.model.Customer;
import com.gravity.ecommerce.model.Order;
import com.gravity.ecommerce.repository.CustomerRepository;
import com.gravity.ecommerce.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final OrderMapper orderMapper;

    public OrderService(OrderRepository orderRepository, CustomerRepository customerRepository, OrderMapper orderMapper) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.orderMapper = orderMapper;
    }

    // Create
    @Transactional
    public OrderDTO createOrder(OrderDTO dto) {
        Customer customer = customerRepository.findById(dto.getCustomerId())
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + dto.getCustomerId()));

        Order order = orderMapper.toEntity(dto);
        order.setCustomer(customer);

        Order saved = orderRepository.save(order);
        return orderMapper.toDTO(saved);
    }

    // Read all
    public List<OrderDTO> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(orderMapper::toDTO)
                .collect(Collectors.toList());
    }

    // Read by ID
    public OrderDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));
        return orderMapper.toDTO(order);
    }

    // Update
    @Transactional
    public OrderDTO updateOrder(Long id, OrderDTO dto) {
        Order existing = orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + id));

        if (dto.getCustomerId() != null) {
            Customer customer = customerRepository.findById(dto.getCustomerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + dto.getCustomerId()));
            existing.setCustomer(customer);
        }

        if (dto.getOrderDate() != null) {
            existing.setOrderDate(dto.getOrderDate());
        }

        Order updated = orderRepository.save(existing);
        return orderMapper.toDTO(updated);
    }

    // Delete
    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new ResourceNotFoundException("Order not found with ID: " + id);
        }
        orderRepository.deleteById(id);
    }
}
