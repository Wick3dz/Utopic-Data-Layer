package com.example.springsql.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.springsql.entity.*;


public interface CustomerRepository extends JpaRepository<Customer, Long> {
    
}
