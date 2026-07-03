package com.example.springsql.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springsql.dto.CustomerResponse;
import com.example.springsql.entity.*;

@RestController
@RequestMapping("/api")
public class CustomerController {
    
    @GetMapping("/customers/{id}")
    public Customer getById(@PathVariable Long id) {

        return new Customer(
            id,
            "Budi Santoso",
            "2171100206039005",
            "082282020525"
        );
    }    

}
