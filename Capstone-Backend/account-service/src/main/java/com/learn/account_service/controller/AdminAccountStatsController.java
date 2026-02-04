package com.learn.account_service.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.account_service.enums.AccountStatus;
import com.learn.account_service.repository.AccountRepository;

@RestController
@RequestMapping("/admin/accounts")
public class AdminAccountStatsController {

    private final AccountRepository accountRepository;

    public AdminAccountStatsController(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @GetMapping("/stats")
    public Map<String, Long> getAccountStats() {

        Map<String, Long> stats = new HashMap<>();

        stats.put("totalAccounts", accountRepository.count());
        stats.put(
            "pendingAccounts",
            accountRepository.countByStatus(AccountStatus.PENDING)
        );

        return stats;
    }
}
