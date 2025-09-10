package com.gravity.ecommerce.controller;

import com.gravity.ecommerce.model.OrderItem;
import com.gravity.ecommerce.service.OrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order-items")
public class OrderItemController {

    @Autowired
    private OrderItemService orderItemService;

    // Create order item
    @PostMapping
    public ResponseEntity<String> createOrderItem(@RequestBody OrderItem item) {
        OrderItem saved = orderItemService.createOrderItem(item);
        return ResponseEntity.ok("Order item created successfully with ID: " + saved.getId());
    }

    // Read all order items
    @GetMapping
    public ResponseEntity<List<OrderItem>> getAllOrderItems() {
        return ResponseEntity.ok(orderItemService.getAllOrderItems());
    }

    // Read order item by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getOrderItemById(@PathVariable Long id) {
        return orderItemService.getOrderItemById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.badRequest().body("Order item not found with ID: " + id));
    }

    // Update order item
    @PutMapping("/{id}")
    public ResponseEntity<String> updateOrderItem(@PathVariable Long id, @RequestBody OrderItem updatedItem) {
        return orderItemService.updateOrderItem(id, updatedItem)
                .map(i -> ResponseEntity.ok("Order item updated successfully"))
                .orElseGet(() -> ResponseEntity.badRequest().body("Order item not found with ID: " + id));
    }

    // Delete order item
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrderItem(@PathVariable Long id) {
        boolean deleted = orderItemService.deleteOrderItem(id);
        if (deleted) {
            return ResponseEntity.ok("Order item deleted successfully");
        }
        return ResponseEntity.badRequest().body("Order item not found with ID: " + id);
    }
}
