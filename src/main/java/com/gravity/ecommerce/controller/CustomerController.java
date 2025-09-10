package com.gravity.ecommerce.controller;

import com.gravity.ecommerce.dto.CustomerDTO;
import com.gravity.ecommerce.model.Customer;
import com.gravity.ecommerce.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    // Create customer
    @PostMapping
    public ResponseEntity<String> createCustomer(@Valid @RequestBody CustomerDTO dto) {
        Customer saved = customerService.createCustomer(dto);
        return ResponseEntity.ok("✅ Customer created with ID: " + saved.getId());
    }

    // Get all customers
    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    // Get customer by ID
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        return ResponseEntity.ok(customerService.getCustomerById(id));
    }

    // Update customer
    @PutMapping("/{id}")
    public ResponseEntity<String> updateCustomer(@PathVariable Long id, @Valid @RequestBody CustomerDTO dto) {
        customerService.updateCustomer(id, dto);
        return ResponseEntity.ok("✅ Customer updated successfully");
    }

    // Delete customer
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.ok("🗑️ Customer deleted successfully");
    }
}
