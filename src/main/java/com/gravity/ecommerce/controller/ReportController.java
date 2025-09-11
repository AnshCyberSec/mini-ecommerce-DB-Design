package com.gravity.ecommerce.controller;

import com.gravity.ecommerce.service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;
    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/orders-details")
    public ResponseEntity<List<Object[]>> getOrdersWithDetails() {
        return ResponseEntity.ok(reportService.getAllOrdersWithDetails());
    }

    @GetMapping("/total-spend-per-customer")
    public ResponseEntity<List<Object[]>> getTotalSpendPerCustomer() {
        return ResponseEntity.ok(reportService.getTotalSpendPerCustomer());
    }

    @GetMapping("/total-sales-per-product")
    public ResponseEntity<List<Object[]>> getTotalSalesPerProduct() {
        return ResponseEntity.ok(reportService.getTotalSalesPerProduct());
    }

    @GetMapping("/customers-more-than-3-orders")
    public ResponseEntity<List<Object[]>> getCustomersWithMoreThanThreeOrders() {
        return ResponseEntity.ok(reportService.getCustomersWithMoreThanThreeOrders());
    }
}
