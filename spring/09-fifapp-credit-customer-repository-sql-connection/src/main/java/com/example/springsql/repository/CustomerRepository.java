package com.example.springsql.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.springsql.entity.Customer;

@Repository
public class CustomerRepository {

    private final List<Customer> customers = new ArrayList<>(List.of(
            new Customer(1L, "Budi Santoso", "2171100206039005", "082282020525"),
            new Customer(2L, "Siti Aminah", "2171100206039006", "081234567890"),
            new Customer(3L, "Joko Widodo", "2171100206039007", "089876543210")));

    public List<Customer> findAll() {
        return customers;
    }

    public Optional<Customer> findById(Long id) {
        return customers.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    public Customer save(Customer customer) {
        customers.add(customer);
        return customer;
    }

    public Long getNextId() {
        return customers.stream()
                .mapToLong(Customer::getId)
                .max()
                .orElse(0L) + 1;
    }
}