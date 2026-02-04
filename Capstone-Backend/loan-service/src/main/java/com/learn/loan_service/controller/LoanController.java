package com.learn.loan_service.controller;

import com.learn.loan_service.model.Loan;
import com.learn.loan_service.service.LoanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loan")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping("/applyLoan")
    public Loan applyLoan(@RequestBody Loan loan) {
        return loanService.applyLoan(loan);
    }

    @GetMapping("/viewLoan/{loanId}")
    public Loan getLoanById(@PathVariable Long loanId) {
        return loanService.getLoanById(loanId);
    }

    @GetMapping("/viewLoansByUser/{accountId}")
    public List<Loan> getLoansByAccount(@PathVariable Long accountId) {
        return loanService.getLoansByAccount(accountId);
    }



    @PutMapping("/updateLoanStatus/{loanId}")
    public Loan updateLoanStatus(
            @PathVariable Long loanId,
            @RequestParam String status) {
        return loanService.updateLoanStatus(loanId, status);
    }
}
