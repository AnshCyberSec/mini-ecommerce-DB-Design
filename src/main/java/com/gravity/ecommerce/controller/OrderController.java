package com.gravity.ecommerce.controller;

import com.gravity.ecommerce.model.Order;
import com.gravity.ecommerce.model.OrderItem;
import com.gravity.ecommerce.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // Create order
    @PostMapping
    public ResponseEntity<String> createOrder(@RequestBody Order order) {
        Order saved = orderService.createOrder(order);
        return ResponseEntity.ok("Order created successfully with ID: " + saved.getId());
    }

    // Create order with items
    @PostMapping("/with-items")
    public ResponseEntity<String> createOrderWithItems(@RequestBody OrderWithItemsRequest request) {
        Order saved = orderService.createOrderWithItems(request.getOrder(), request.getItems());
        return ResponseEntity.ok("Order with items created successfully with Order ID: " + saved.getId());
    }

    // Read all orders
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    // Read order by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getOrderById(@PathVariable Long id) {
        return orderService.getOrderById(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.badRequest().body("Order not found with ID: " + id));
    }

    // Update order
    @PutMapping("/{id}")
    public ResponseEntity<String> updateOrder(@PathVariable Long id, @RequestBody Order updatedOrder) {
        return orderService.updateOrder(id, updatedOrder)
                .map(o -> ResponseEntity.ok("Order updated successfully"))
                .orElseGet(() -> ResponseEntity.badRequest().body("Order not found with ID: " + id));
    }

    // Delete order
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteOrder(@PathVariable Long id) {
        boolean deleted = orderService.deleteOrder(id);
        if (deleted) {
            return ResponseEntity.ok("Order deleted successfully");
        }
        return ResponseEntity.badRequest().body("Order not found with ID: " + id);
    }

    // DTO class for /with-items request
    public static class OrderWithItemsRequest {
        private Order order;
        private List<OrderItem> items;

        public Order getOrder() {
            return order;
        }

        public void setOrder(Order order) {
            this.order = order;
        }

        public List<OrderItem> getItems() {
            return items;
        }

        public void setItems(List<OrderItem> items) {
            this.items = items;
        }
    }
}
