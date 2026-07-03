package com.example.springsql.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import com.example.springsql.entity.*;

@RepositoryRestResource(path = "members")
//ganti path manual
public interface CustomerRepository extends JpaRepository<Customer, Long> {
    //karena namanya Customer, otomatis pathnya jadi Customers (plural nambah S)
}
