package com.gravity.ecommerce.service;

import com.gravity.ecommerce.dto.OrderItemDTO;
import com.gravity.ecommerce.exception.ResourceNotFoundException;
import com.gravity.ecommerce.mapper.OrderItemMapper;
import com.gravity.ecommerce.model.Order;
import com.gravity.ecommerce.model.OrderItem;
import com.gravity.ecommerce.model.Product;
import com.gravity.ecommerce.repository.OrderItemRepository;
import com.gravity.ecommerce.repository.OrderRepository;
import com.gravity.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final OrderItemMapper orderItemMapper;

    public OrderItemService(OrderItemRepository orderItemRepository,
                            OrderRepository orderRepository,
                            ProductRepository productRepository,
                            OrderItemMapper orderItemMapper) {
        this.orderItemRepository = orderItemRepository;
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.orderItemMapper = orderItemMapper;
    }


//     Create an order item

    @Transactional
    public OrderItemDTO createOrderItem(OrderItemDTO dto) {
        Order order = orderRepository.findById(dto.getOrderId())
                .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + dto.getOrderId()));

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + dto.getProductId()));

        OrderItem item = orderItemMapper.toEntity(dto);
        item.setOrder(order);
        item.setProduct(product);

        OrderItem saved = orderItemRepository.save(item);
        return orderItemMapper.toDTO(saved);
    }

//    Read All
    public List<OrderItemDTO> getAllOrderItems() {
        return orderItemRepository.findAll()
                .stream()
                .map(orderItemMapper::toDTO)
                .collect(Collectors.toList());
    }

//    Read By Id
    public OrderItemDTO getOrderItemById(Long id) {
        return orderItemRepository.findById(id)
                .map(orderItemMapper::toDTO)
                .orElseThrow(() -> new ResourceNotFoundException("OrderItem not found with ID: " + id));
    }


//      update quantity, product or order by providing corresponding IDs in DTO

    @Transactional
    public OrderItemDTO updateOrderItem(Long id, OrderItemDTO dto) {
        OrderItem existing = orderItemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("OrderItem not found with ID: " + id));

        if (dto.getOrderId() != null) {
            Order order = orderRepository.findById(dto.getOrderId())
                    .orElseThrow(() -> new ResourceNotFoundException("Order not found with ID: " + dto.getOrderId()));
            existing.setOrder(order);
        }

        if (dto.getProductId() != null) {
            Product product = productRepository.findById(dto.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found with ID: " + dto.getProductId()));
            existing.setProduct(product);
        }

        if (dto.getQuantity() != null) {
            existing.setQuantity(dto.getQuantity());
        }


        OrderItem updated = orderItemRepository.save(existing);
        return orderItemMapper.toDTO(updated);
    }

//    Delete
    public void deleteOrderItem(Long id) {
        if (!orderItemRepository.existsById(id)) {
            throw new ResourceNotFoundException("OrderItem not found with ID: " + id);
        }
        orderItemRepository.deleteById(id);
    }
}
