package com.learn.loan_service.model;

import com.learn.loan_service.enums.LoanType;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "loan")
@Data
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanId;

    
    @Column(nullable = false)
    private Long accountId;

    @Column(nullable = false)
    private String fullName;

    @Column(nullable = false)
    private Double loanAmount;

    @Column(nullable = false)
    private Double emi;

    @Column(nullable = false)
    private Integer tenure;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanType loanType;
    private Double monthlyIncome;
    private String occupationType;
    private String incomeProofType;
    private Boolean selfDeclarationAccepted;

    @Column(nullable = false)
    private String status;
}
