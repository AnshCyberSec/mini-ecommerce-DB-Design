package com.gravity.ecommerce.service;

import org.springframework.stereotype.Service;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.Query;
import java.util.List;

@Service
public class ReportService {

    @SuppressWarnings("unused")
    @PersistenceContext
    private EntityManager entityManager;

    // All orders with customer + product details
    public List<Object[]> getAllOrdersWithDetails() {
        String jpql = "SELECT o.id, o.orderDate, c.name, c.email, p.name, p.price, oi.quantity " +
                "FROM Order o " +
                "JOIN o.customer c " +
                "JOIN o.orderItems oi " +
                "JOIN oi.product p";
        Query query = entityManager.createQuery(jpql);
        @SuppressWarnings("unchecked")
        List<Object[]> result = query.getResultList();
        return result;
    }

    // Total spend per customer
    public List<Object[]> getTotalSpendPerCustomer() {
        String jpql = "SELECT c.name, SUM(p.price * oi.quantity) " +
                "FROM OrderItem oi " +
                "JOIN oi.order o " +
                "JOIN o.customer c " +
                "JOIN oi.product p " +
                "GROUP BY c.name";
        Query query = entityManager.createQuery(jpql);
        @SuppressWarnings("unchecked")
        List<Object[]> result = query.getResultList();
        return result;
    }

    // Total sales per product
    public List<Object[]> getTotalSalesPerProduct() {
        String jpql = "SELECT p.name, SUM(oi.quantity) " +
                "FROM OrderItem oi " +
                "JOIN oi.product p " +
                "GROUP BY p.name";
        Query query = entityManager.createQuery(jpql);
        @SuppressWarnings("unchecked")
        List<Object[]> result = query.getResultList();
        return result;
    }

    // Customers who ordered more than 3 times
    public List<Object[]> getCustomersWithMoreThanThreeOrders() {
        String jpql = "SELECT c.name, COUNT(o.id) " +
                "FROM Order o " +
                "JOIN o.customer c " +
                "GROUP BY c.name " +
                "HAVING COUNT(o.id) > 3";
        Query query = entityManager.createQuery(jpql);
        @SuppressWarnings("unchecked")
        List<Object[]> result = query.getResultList();
        return result;
    }
}
