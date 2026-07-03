package com.example.springsql.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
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

    @PostMapping("/customers")
    public Customer addCustomer(@RequestBody Customer customer) {

        customer.setId(null);

        Customer dbCustomer = customerService.save(customer);

        return dbCustomer;
}

    @PutMapping("/customers")
    public Customer updateCustomer(@RequestBody Customer customer) {

        Customer dbCustomer = customerService.findById(customer.getId());

        if (dbCustomer == null) {
            throw new CustomerNotFoundException(customer.getId());
        }

        return customerService.save(customer);
    }

    
    @DeleteMapping("/customers/{customerId}")
    public String deleteCustomer(@PathVariable Long customerId){

        Customer delCustomer= customerService.findById(customerId);

        if (delCustomer == null){
            throw new CustomerNotFoundException(customerId);
        }

        customerService.deleteById(customerId);

        return "Deleted customer id - " + customerId;
    }


}
