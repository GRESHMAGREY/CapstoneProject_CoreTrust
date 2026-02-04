package com.learn.creditcard_service.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.learn.creditcard_service.repository.CreditCardRepository;

@RestController
@RequestMapping("/admin/credit-cards")
public class AdminCreditCardStatsController {

    private final CreditCardRepository creditCardRepository;

    public AdminCreditCardStatsController(CreditCardRepository creditCardRepository) {
        this.creditCardRepository = creditCardRepository;
    }

    @GetMapping("/stats")
    public Map<String, Long> getCreditCardStats() {

        Map<String, Long> stats = new HashMap<>();

        stats.put("totalCreditCards", creditCardRepository.count());
        stats.put(
            "pendingCreditCards",
            creditCardRepository.countByStatus("PENDING")
        );

        return stats;
    }
}
