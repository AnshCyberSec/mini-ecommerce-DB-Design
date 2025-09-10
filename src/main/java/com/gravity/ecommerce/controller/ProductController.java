package com.gravity.ecommerce.controller;

import com.gravity.ecommerce.dto.ProductDTO;
import com.gravity.ecommerce.model.Product;
import com.gravity.ecommerce.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // Create product
    @PostMapping
    public ResponseEntity<String> createProduct(@Valid @RequestBody ProductDTO dto) {
        Product saved = productService.createProduct(dto);
        return ResponseEntity.ok("✅ Product created with ID: " + saved.getId());
    }

    // Get all products
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // Get product by ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    // Update product
    @PutMapping("/{id}")
    public ResponseEntity<String> updateProduct(@PathVariable Long id, @Valid @RequestBody ProductDTO dto) {
        productService.updateProduct(id, dto);
        return ResponseEntity.ok("✅ Product updated successfully");
    }

    // Delete product
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.ok("🗑️ Product deleted successfully");
    }
}
