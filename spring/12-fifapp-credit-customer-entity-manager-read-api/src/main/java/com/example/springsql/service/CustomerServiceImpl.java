package com.example.springsql.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.springsql.dao.*;
import com.example.springsql.entity.*;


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
}
