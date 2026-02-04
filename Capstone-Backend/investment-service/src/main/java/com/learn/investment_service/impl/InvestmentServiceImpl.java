package com.learn.investment_service.impl;

import com.learn.investment_service.service.InvestmentService;
import com.learn.investment_service.util.CreditScoreUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InvestmentServiceImpl implements InvestmentService {

    @Autowired
    private CreditScoreUtil creditScoreUtil;

    @Override
    public List<String> getInvestmentSuggestions(Long customerId) {

        int creditScore = creditScoreUtil.getCreditScore(customerId);

        if (creditScore < 580) {
            return List.of(
                    "Savings Account",
                    "Fixed Deposit",
                    "Recurring Deposit",
                    "Government Bonds"
            );
        } 
        else if (creditScore <= 739) {
            return List.of(
                    "Balanced Mutual Funds",
                    "Debt Mutual Funds",
                    "Index Funds",
                    "Systematic Investment Plan (SIP)"
            );
        } 
        else {
            return List.of(
                    "Equity Mutual Funds",
                    "ELSS Tax Saving Funds",
                    "Blue-chip Stocks",
                    "Exchange Traded Funds (ETFs)"
            );
        }
    }
}
