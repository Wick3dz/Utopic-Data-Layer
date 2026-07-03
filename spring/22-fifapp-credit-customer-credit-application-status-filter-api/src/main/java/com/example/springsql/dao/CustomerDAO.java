package com.example.springsql.dao;

import com.example.springsql.entity.Customer;

import java.util.List;

import org.springframework.stereotype.Repository;

public interface CustomerDAO {
    List<Customer> findAll();

    Customer findById(Long id);

    Customer save (Customer customer);

    public void deleteById(Long id);
}
