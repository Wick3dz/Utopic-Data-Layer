package com.example.springsql.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.springsql.dao.*;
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
    public Customer findById(Long id){
        Optional<Customer> result = customerRepository.findById(id);
        if (result.isPresent()){
            return result.get();
        }

        return null;
    }

    @Override
    public Customer findByEmail(String email) {
        Optional<Customer> result = customerRepository.findByEmailUsingJpql(email);
        if (result.isPresent()) {
            return result.get();
        }

        return null;
    }

    
    @Override
    @Transactional
    public Customer save (Customer customer){
        return customerRepository.save(customer);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        customerRepository.deleteById(id);
    }

}
