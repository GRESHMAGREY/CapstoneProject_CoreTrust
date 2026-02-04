package com.learn.loan_service.service;

import com.learn.loan_service.model.Loan;
import java.util.List;

public interface LoanService {

    Loan applyLoan(Loan loan);

    Loan getLoanById(Long loanId);

    List<Loan> getLoansByAccount(Long accountId);

    Loan updateLoanStatus(Long loanId, String status);

    List<Loan> getAllLoans();
}
