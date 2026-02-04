package com.learn.loan_service.dto;

import com.learn.loan_service.enums.LoanType;
import lombok.Data;

@Data
public class LoanRequestDTO {

    private String fullName;
    private Double loanAmount;
    private Integer tenure;
    private Double emi;
    private LoanType loanType;
    private Long customerId;
}
