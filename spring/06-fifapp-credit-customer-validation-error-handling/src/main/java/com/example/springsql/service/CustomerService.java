package com.example.springsql.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.springsql.dto.CustomerRequest;
import com.example.springsql.dto.CustomerResponse;
import com.example.springsql.entity.Customer;
import com.example.springsql.exception.*;

@Service
public class CustomerService {

    private final List<Customer> customers = new ArrayList<>(List.of(
            new Customer(1L, "Budi Santoso", "2171100206039005", "082282020525"),
            new Customer(2L, "Siti Aminah", "2171100206039006", "081234567890"),
            new Customer(3L, "Joko Widodo", "2171100206039007", "089876543210")
    ));
    public Customer getById(Long id) {
        return customers.stream()
                .filter(cust -> cust.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    public List<Customer> getAll() {
        return customers;
    }

    //5A TANPA DTO
    public Customer postCustomer(Customer request){
        
        Long id = customers.stream()
                .mapToLong(Customer::getId)
                .max()
                .orElse(0L) + 1;

        Customer newCustomer = new Customer(
            id,
            request.getFullName(),
            request.getIdentityNumber(),
            request.getPhoneNumber()
        );

        customers.add(newCustomer);
        return newCustomer;

    }

    //5B DENGAN DTO
    public CustomerResponse postCustomerDTO(CustomerRequest request) {

        Long id = customers.stream()
                .mapToLong(Customer::getId)
                .max()
                .orElse(0L) + 1;

        Customer newCustomer = new Customer(
                id,
                request.getFullName(),
                request.getIdentityNumber(),
                request.getPhoneNumber());

        customers.add(newCustomer);
        return toResponse(newCustomer);

    }

    private CustomerResponse toResponse(Customer c) {
        return new CustomerResponse(
                c.getId(),
                c.getFullName(),
                c.getIdentityNumber(),
                c.getPhoneNumber());
    }
        
}
