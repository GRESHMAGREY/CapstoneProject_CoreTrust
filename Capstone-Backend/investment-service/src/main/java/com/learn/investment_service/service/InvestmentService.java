package com.learn.investment_service.service;

import java.util.List;

public interface InvestmentService {

    List<String> getInvestmentSuggestions(Long customerId);
}
