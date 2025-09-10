package com.gravity.ecommerce.service;

import com.gravity.ecommerce.dto.CustomerDTO;
import com.gravity.ecommerce.exception.ResourceNotFoundException;
import com.gravity.ecommerce.model.Customer;
import com.gravity.ecommerce.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    // Create
    @Transactional
    public Customer createCustomer(CustomerDTO dto) {
        Customer customer = new Customer();
        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        return customerRepository.save(customer);
    }

    // Read all
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    // Read by ID
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + id));
    }

    // Update
    @Transactional
    public Customer updateCustomer(Long id, CustomerDTO dto) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + id));
        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        return customerRepository.save(customer);
    }

    // Delete
    @Transactional
    public void deleteCustomer(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with ID: " + id));
        customerRepository.delete(customer);
    }
}
