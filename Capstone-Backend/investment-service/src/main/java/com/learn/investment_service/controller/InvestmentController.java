package com.learn.investment_service.controller;

import com.learn.investment_service.service.InvestmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/investment")
public class InvestmentController {

    @Autowired
    private InvestmentService investmentService;

    @GetMapping("/viewInvestmentSuggestions/{customerId}")
    public List<String> getInvestmentSuggestions(@PathVariable Long customerId) {
        return investmentService.getInvestmentSuggestions(customerId);
    }
}
