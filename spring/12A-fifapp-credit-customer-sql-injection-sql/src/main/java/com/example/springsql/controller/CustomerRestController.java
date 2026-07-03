package com.example.springsql.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.springsql.service.CustomerService;
import com.example.springsql.common.CustomerNotFoundException;
import com.example.springsql.entity.Customer;

@RestController
@RequestMapping("/api")
public class CustomerRestController {
    private final CustomerService customerService;

    public CustomerRestController(CustomerService customerService) {
        this.customerService = customerService;
    }

    
    @GetMapping("/customers")
    public List<Customer> findAll() {
        return customerService.findAll();
    }

    @GetMapping("/customers/{customerId}")
    public Customer getCustomer(@PathVariable Long customerId) {
        Customer customer = customerService.findById(customerId);

        if (customer == null) {
            throw new CustomerNotFoundException(customerId);
        }

        return customer;
    }

    @GetMapping("/customers/search/before")
    public List<Customer> searchBefore(@RequestParam String fullName){
        return customerService.findByFullNameBefore(fullName);
    }

    @GetMapping("/customers/search/after")
    public List<Customer> searchAfter(@RequestParam String fullName) {
        return customerService.findByFullNameAfter(fullName);
    }
}
