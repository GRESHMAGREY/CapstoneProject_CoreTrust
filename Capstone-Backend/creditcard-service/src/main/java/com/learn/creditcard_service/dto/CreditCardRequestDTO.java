package com.learn.creditcard_service.dto;

import lombok.Data;

@Data
public class CreditCardRequestDTO {

    private String cardType;
    private Double creditLimit;
    private Long customerId;
    private Long accountId;

    private Double monthlyIncome;

    private String occupationType;
}
