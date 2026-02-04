package com.learn.user_service.model;

import com.learn.user_service.enums.LoanType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "loan")
@Data
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanId;

    private String fullName;
    private Double loanAmount;
    private Integer tenure;
    private Double emi;
    private String status;
    @Enumerated(EnumType.STRING)
    private LoanType loanType;


    private Long customerId; // FK reference
}
