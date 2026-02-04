package com.learn.loan_service.controller;

import com.learn.loan_service.model.Loan;
import com.learn.loan_service.service.LoanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/loan")
public class AdminLoanController {

    private final LoanService loanService;

    public AdminLoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @GetMapping("/all")
    public List<Loan> getAllLoans() {
        return loanService.getAllLoans();
    }

    @PutMapping("/updateStatus/{loanId}")
    public Loan updateLoanStatus(
            @PathVariable Long loanId,
            @RequestParam String status
    ) {
        return loanService.updateLoanStatus(loanId, status);
    }
}

