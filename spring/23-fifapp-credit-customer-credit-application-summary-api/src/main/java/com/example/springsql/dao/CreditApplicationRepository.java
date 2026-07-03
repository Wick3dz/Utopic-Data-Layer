package com.example.springsql.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.springsql.entity.CreditApplication;

public interface CreditApplicationRepository extends JpaRepository<CreditApplication, Long> {
    List<CreditApplication> findByStatus(String status);
    //findBy nama kolom, kalo mau custom, harus pakq query sql
    //save, findAll(), findById() itu bawaan jpa
}
