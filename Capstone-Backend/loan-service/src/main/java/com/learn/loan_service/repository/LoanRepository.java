package com.learn.loan_service.repository;

import com.learn.loan_service.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {

   
    List<Loan> findByAccountId(Long accountId);

    long countByStatus(String status);
}
