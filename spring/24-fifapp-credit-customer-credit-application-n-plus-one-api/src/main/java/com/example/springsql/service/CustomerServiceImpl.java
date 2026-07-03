package com.example.springsql.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.springsql.dao.*;
import com.example.springsql.dto.CreateCustomerRequest;
import com.example.springsql.dto.CustomerResponse;
import com.example.springsql.entity.*;

import jakarta.transaction.Transactional;


@Service
public class CustomerServiceImpl implements CustomerService{
    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }

    @Override
    public List<Customer> findAll(){
        return customerRepository.findAll();
    }

    @Override
    public CustomerResponse getCustomerById(Long id){
        Optional<Customer> customer  = customerRepository.findById(id);
        if(customer.isPresent()){
            return toResponse(customer.get());
        }

        return null;
    }

    
    @Override
    @Transactional
    public CustomerResponse createCustomer(CreateCustomerRequest request){
        Customer customer = new Customer(
            request.getFullName(),
            request.getPhoneNumber(),
            request.getEmail()
        );

        Customer savedCustomer = customerRepository.save(customer);

        return toResponse(savedCustomer);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        customerRepository.deleteById(id);
    }

    private CustomerResponse toResponse(Customer customer){
        return new CustomerResponse(
            customer.getId(),
            customer.getFullName(),
            customer.getPhoneNumber(),
            customer.getEmail()
        );
    }

}
