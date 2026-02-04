package com.learn.investment_service.util;

import org.springframework.stereotype.Component;

@Component
public class CreditScoreUtil {

    public int getCreditScore(Long customerId) {

   
        if (customerId % 3 == 0) {
            return 750; // High score
        } else if (customerId % 2 == 0) {
            return 650; // Medium score
        } else {
            return 500; // Low score
        }
    }
}
