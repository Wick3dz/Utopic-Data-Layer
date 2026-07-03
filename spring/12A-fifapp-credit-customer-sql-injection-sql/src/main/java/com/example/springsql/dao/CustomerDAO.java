package com.example.springsql.dao;

import com.example.springsql.entity.Customer;

import java.util.List;


public interface CustomerDAO {
    List<Customer> findAll();

    Customer findById(Long id);

    List<Customer> findByFullNameBefore(String fullName);
    
    List<Customer> findByFullNameAfter(String fullName);
}
