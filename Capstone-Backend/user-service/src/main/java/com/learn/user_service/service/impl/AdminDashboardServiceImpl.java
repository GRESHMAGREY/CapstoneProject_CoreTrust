package com.learn.user_service.service.impl;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.learn.user_service.enums.AccountStatus;
import com.learn.user_service.repository.AccountRepository;
import com.learn.user_service.repository.CreditCardRepository;
import com.learn.user_service.repository.LoanRepository;
import com.learn.user_service.repository.UserRepository;
import com.learn.user_service.service.AdminDashboardService;

@Service
public class AdminDashboardServiceImpl implements AdminDashboardService {

    private final UserRepository userRepository;
    private final AccountRepository accountRepository;
    private final LoanRepository loanRepository;
    private final CreditCardRepository creditCardRepository;

    public AdminDashboardServiceImpl(
            UserRepository userRepository,
            AccountRepository accountRepository,
            LoanRepository loanRepository,
            CreditCardRepository creditCardRepository
    ) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.loanRepository = loanRepository;
        this.creditCardRepository = creditCardRepository;
    }

    @Override
    public Map<String, Long> getDashboardStats() {

        Map<String, Long> stats = new HashMap<>();

        stats.put("totalUsers", userRepository.count());
        stats.put("totalAccounts", accountRepository.count());
        stats.put("pendingAccounts",
                accountRepository.countByStatus(AccountStatus.PENDING));
        stats.put("pendingLoans",
                loanRepository.countByStatus("PENDING"));
        stats.put("pendingCreditCards",
                creditCardRepository.countByStatus("PENDING"));

        return stats;
    }
}

