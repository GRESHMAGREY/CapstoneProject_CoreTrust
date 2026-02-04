package com.learn.creditcard_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "credit_card")
@Data
public class CreditCard {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long cardId;
	private String cardType;
	private Double creditLimit;
	private String status;
	private Long customerId;
	private Long accountId;
	private Double monthlyIncome;
	private String occupationType;
	private Integer creditScore;
}