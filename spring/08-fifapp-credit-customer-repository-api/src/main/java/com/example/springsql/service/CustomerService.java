package com.example.springsql.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.springsql.dto.CustomerRequest;
import com.example.springsql.dto.CustomerResponse;
import com.example.springsql.entity.Customer;
import com.example.springsql.exception.*;
import com.example.springsql.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class CustomerService {

    private final CustomerRepository repository;

    public Customer getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    public List<Customer> getAll() {
        return repository.findAll();
    }

    //5A TANPA DTO
    public Customer postCustomer(Customer request){
        
        Long id = repository.getNextId();
        Customer newCustomer = new Customer(
            id,
            request.getFullName(),
            request.getIdentityNumber(),
            request.getPhoneNumber()
        );

        Customer save = repository.save(newCustomer);
        return save;

    }

    //5B DENGAN DTO
    public CustomerResponse postCustomerDTO(CustomerRequest request) {

        Long id = repository.getNextId();

        Customer newCustomer = new Customer(
                id,
                request.getFullName(),
                request.getIdentityNumber(),
                request.getPhoneNumber());

        Customer save = repository.save(newCustomer);
        return toResponse(save);

    }

    private CustomerResponse toResponse(Customer c) {
        return new CustomerResponse(
                c.getId(),
                c.getFullName(),
                c.getIdentityNumber(),
                c.getPhoneNumber());
    }
        
}
