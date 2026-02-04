package com.learn.user_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.learn.user_service.model.Loan;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    List<Loan> findByCustomerId(Long customerId);
    List<Loan> findAll();
    long countByStatus(String status);


}

