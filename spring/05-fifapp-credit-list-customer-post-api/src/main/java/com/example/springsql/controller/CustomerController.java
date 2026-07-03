package com.example.springsql.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springsql.dto.CustomerRequest;
import com.example.springsql.dto.CustomerResponse;
import com.example.springsql.entity.*;
import com.example.springsql.service.*;

import jakarta.annotation.PostConstruct;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api")
public class CustomerController {

    private final CustomerService service;
    // public CustomerController(CustomerService service) {
    //     this.service = service;
    // }
    
    @GetMapping("/customers/{id}")
    public Customer getById(@PathVariable Long id) {

        // Customer response = service.getById(id);
        // return response;
        return service.getById(id);
    }
    
    @GetMapping("/customers")
    public List<Customer> getAllCustomers() {
        // List<Customer> response = service.getAll();
        // return response;
        return service.getAll();
    }

    // 5A TANPA DTO
    @PostMapping("/customers")
    public Customer createCustomer(@Valid @RequestBody Customer request){
        return service.postCustomer(request);
    }


    //5B DENGAN DTO
    @PostMapping("/customers/dto")
    public CustomerResponse createCustomerdto(@Valid @RequestBody CustomerRequest request){
        return service.postCustomerDTO(request);
    }

}
