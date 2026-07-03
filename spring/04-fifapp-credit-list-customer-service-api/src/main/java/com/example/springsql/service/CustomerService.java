package com.example.springsql.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.springsql.entity.Customer;

@Service
public class CustomerService {

    private final List<Customer> customers = List.of(
            new Customer(1L, "Budi Santoso", "2171100206039005", "082282020525"),
            new Customer(2L, "Siti Aminah", "2171100206039006", "081234567890"),
            new Customer(3L, "Joko Widodo", "2171100206039007", "089876543210"));

    public Customer getById(Long id) {
        return customers.stream()
                .filter(cust -> cust.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public List<Customer> getAll() {
        return customers;
    }
        
}
