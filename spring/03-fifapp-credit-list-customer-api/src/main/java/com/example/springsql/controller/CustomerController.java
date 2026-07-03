package com.example.springsql.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springsql.entity.*;

@RestController
@RequestMapping("/api")
public class CustomerController {
    
    @GetMapping("/customers/{id}")
    public Customer getById(@PathVariable Long id) {

        return new Customer(
            id,
            "Budi Santoso",
            "2171100206039005",
            "082282020525"
        );
    }
    
    private final List<Customer> customers =  List.of(
        new Customer(1L, "Budi Santoso", "2171100206039005", "082282020525"),
        new Customer(2L, "Siti Aminah", "2171100206039006", "081234567890"),
        new Customer(3L, "Joko Widodo", "2171100206039007", "089876543210")
    );

    @GetMapping("/customers")
    public List<Customer> getAllCustomers() {
        return customers;
    }


}
