package com.example.springsql.service;

import java.util.List;

import com.example.springsql.dto.CreateCustomerRequest;
import com.example.springsql.dto.CustomerResponse;
import com.example.springsql.entity.Customer;

public interface CustomerService {
    List<Customer> findAll();

    CustomerResponse getCustomerById(Long id);

    CustomerResponse createCustomer(CreateCustomerRequest request);

    public void deleteById(Long id);
}
