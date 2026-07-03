package com.example.springsql.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.springsql.entity.Customer;


public interface CustomerService {
    List<Customer> findAll();

    Customer findById(Long id);
    
    Customer findByEmail(String email);
    
    Customer save(Customer customer);

    public void deleteById(Long id);
}
