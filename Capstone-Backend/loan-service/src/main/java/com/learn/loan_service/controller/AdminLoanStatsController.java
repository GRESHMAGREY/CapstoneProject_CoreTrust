package com.learn.loan_service.controller;

import com.learn.loan_service.repository.LoanRepository;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin/loans")
public class AdminLoanStatsController {

    private final LoanRepository loanRepository;

    public AdminLoanStatsController(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @GetMapping("/stats")
    public Map<String, Long> getLoanStats() {

        Map<String, Long> stats = new HashMap<>();

        stats.put("totalLoans", loanRepository.count());
        stats.put("pendingLoans", loanRepository.countByStatus("PENDING"));

        return stats;
    }
}
