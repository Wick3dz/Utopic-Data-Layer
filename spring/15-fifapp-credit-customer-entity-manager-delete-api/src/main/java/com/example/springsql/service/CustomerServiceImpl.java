package com.example.springsql.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.springsql.dao.*;
import com.example.springsql.entity.*;

import jakarta.transaction.Transactional;


@Service
public class CustomerServiceImpl implements CustomerService{
    private final CustomerDAO customerDAO;

    public CustomerServiceImpl(CustomerDAO customerDAO){
        this.customerDAO = customerDAO;
    }

    @Override
    public List<Customer> findAll(){
        return customerDAO.findAll();
    }

    @Override
    public Customer findById(Long id){
        return customerDAO.findById(id);
    }

    
    @Override
    @Transactional
    public Customer save (Customer customer){
        return customerDAO.save(customer);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        customerDAO.deleteById(id);
    }

}
