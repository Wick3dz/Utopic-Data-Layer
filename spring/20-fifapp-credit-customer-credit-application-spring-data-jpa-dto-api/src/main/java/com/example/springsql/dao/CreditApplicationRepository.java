package com.example.springsql.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springsql.entity.CreditApplication;

public interface CreditApplicationRepository extends JpaRepository<CreditApplication, Long> {
    
}
