package com.example.springsql.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.springsql.entity.CreditApplication;

public interface CreditApplicationRepository extends JpaRepository<CreditApplication, Long> {
    List<CreditApplication> findByStatus(String status);
    //findBy nama kolom, kalo mau custom, harus pakq query sql
    //save, findAll(), findById() itu bawaan jpa

    @Query("""
        select creditApplication
        from CreditApplication creditApplication
        join fetch creditApplication.customer
        join fetch creditApplication.vehicle
        """)
List<CreditApplication> findAllWithCustomerAndVehicle();



@Query("""
        select creditApplication
        from CreditApplication creditApplication
        join fetch creditApplication.customer
        join fetch creditApplication.vehicle
        where creditApplication.status = :status
        """)
List<CreditApplication> findByStatusWithCustomerAndVehicle(String status);
}
