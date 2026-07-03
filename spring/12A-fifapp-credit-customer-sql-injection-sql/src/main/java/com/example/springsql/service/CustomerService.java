package com.example.springsql.service;

import java.util.List;


import com.example.springsql.entity.Customer;


public interface CustomerService {
    List<Customer> findAll();

    Customer findById(Long id);
    
    List<Customer> findByFullNameBefore(String fullName);

    List<Customer> findByFullNameAfter(String fullName);
}
