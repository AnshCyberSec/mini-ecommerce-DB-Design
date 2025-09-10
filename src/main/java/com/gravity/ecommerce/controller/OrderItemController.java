package com.gravity.ecommerce.controller;

import com.gravity.ecommerce.dto.OrderItemDTO;
import com.gravity.ecommerce.model.OrderItem;
import com.gravity.ecommerce.service.OrderItemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-items")
public class OrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    // Create OrderItem using DTO
    @PostMapping("/{orderId}")
    public ResponseEntity<String> createOrderItem(@PathVariable Long orderId, @Valid @RequestBody OrderItemDTO dto) {
        OrderItem saved = orderItemService.createOrderItem(dto, orderId);
        return ResponseEntity.ok("✅ OrderItem created with ID: " + saved.getId());
    }

    // Get all
    @GetMapping
    public ResponseEntity<List<OrderItem>> getAllOrderItems() {
        return ResponseEntity.ok(orderItemService.getAllOrderItems());
    }

    // Get by ID
    @GetMapping("/{id}")
    public ResponseEntity<OrderItem> getOrderItemById(@PathVariable Long id) {
        return ResponseEntity.ok(orderItemService.getOrderItemById(id));
    }

    // Update
    @PutMapping("/{id}")
    public ResponseEntity<String> updateOrderItem(@PathVariable Long id, @Valid @RequestBody OrderItemDTO dto) {
        orderItemService.updateOrderItem(id, dto);
        return ResponseEntity.ok("✅ OrderItem updated successfully");
    }

    // Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrderItem(@PathVariable Long id) {
        orderItemService.deleteOrderItem(id);
        return ResponseEntity.ok("🗑️ OrderItem deleted successfully");
    }
}
