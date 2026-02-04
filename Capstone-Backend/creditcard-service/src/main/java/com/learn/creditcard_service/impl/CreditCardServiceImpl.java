package com.learn.creditcard_service.impl;

import com.learn.creditcard_service.model.CreditCard;
import com.learn.creditcard_service.repository.CreditCardRepository;
import com.learn.creditcard_service.service.CreditCardService;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class CreditCardServiceImpl implements CreditCardService {

	private final CreditCardRepository creditCardRepository;
	private final WebClient webClient;

	public CreditCardServiceImpl(CreditCardRepository creditCardRepository, WebClient.Builder webClientBuilder) {
		this.creditCardRepository = creditCardRepository;
		this.webClient = webClientBuilder.build();
	}

	@Override
	public CreditCard applyCreditCard(CreditCard creditCard) {

		// accountId required
		if (creditCard.getAccountId() == null) {
			throw new RuntimeException("Account ID is required to apply credit card");
		}

		// validate account from account-service
		AccountResponse account = webClient.get()
				.uri("http://ACCOUNT-SERVICE/accounts/internal/{accountId}", creditCard.getAccountId()).retrieve()
				.bodyToMono(AccountResponse.class).block();

		if (account == null) {
			throw new RuntimeException("Please open an account before applying credit card");
		}

		if (!"APPROVED".equalsIgnoreCase(account.getStatus())) {
			throw new RuntimeException("Account is not approved. Cannot apply credit card");
		}

		// monthlyIncome + occupation required
		if (creditCard.getMonthlyIncome() == null || creditCard.getMonthlyIncome() <= 0) {
			throw new RuntimeException("Monthly income is required for credit card eligibility");
		}

		if (creditCard.getOccupationType() == null || creditCard.getOccupationType().isBlank()) {
			throw new RuntimeException("Occupation type is required for credit card eligibility");
		}

		// cardType required
		if (creditCard.getCardType() == null || creditCard.getCardType().isBlank()) {
			throw new RuntimeException("Card type is required");
		}

		int score = calculateCreditScore(creditCard.getMonthlyIncome(), creditCard.getOccupationType());

		creditCard.setCreditScore(score);

		String eligibleCardType = getEligibleCardType(score);

		String requestedType = creditCard.getCardType().toUpperCase();
		String finalCardType = downgradeCardIfNeeded(requestedType, eligibleCardType);

		creditCard.setCardType(finalCardType);

		double maxLimit = getMaxLimitByCardType(finalCardType);

		if (creditCard.getCreditLimit() == null || creditCard.getCreditLimit() <= 0) {
			creditCard.setCreditLimit(maxLimit);
		} else {
			if (creditCard.getCreditLimit() > maxLimit) {
				creditCard.setCreditLimit(maxLimit);
			}
		}

		creditCard.setStatus("PENDING");

		return creditCardRepository.save(creditCard);
	}

	@Override
	public CreditCard getCreditCardById(Long cardId) {
		return creditCardRepository.findById(cardId).orElse(null);
	}

	@Override
	public List<CreditCard> getCardsByCustomer(Long customerId) {
		return creditCardRepository.findByCustomerId(customerId);
	}

	@Override
	public CreditCard updateCardStatus(Long cardId, String status) {
		CreditCard card = creditCardRepository.findById(cardId).orElse(null);
		if (card != null) {
			card.setStatus(status);
			return creditCardRepository.save(card);
		}
		return null;
	}

	@Override
	public List<CreditCard> getAllCards() {
		return creditCardRepository.findAll();
	}

	private int calculateCreditScore(Double monthlyIncome, String occupationType) {

		int score;

		if (monthlyIncome < 15000)
			score = 610;
		else if (monthlyIncome < 30000)
			score = 640;
		else if (monthlyIncome < 60000)
			score = 680;
		else if (monthlyIncome < 100000)
			score = 720;
		else if (monthlyIncome < 150000)
			score = 760;
		else
			score = 820;

		String occ = occupationType.toUpperCase();
		switch (occ) {
		case "SALARIED":
		case "EMPLOYED":
			score += 10;
			break;

		case "BUSINESS":
			score += 5;
			break;

		case "SELF_EMPLOYED":
			score += 0;
			break;

		case "RETIRED":
			score -= 10;
			break;

		case "STUDENT":
		default:
			score -= 20;
			break;
		}

		if (score < 300)
			score = 300;
		if (score > 900)
			score = 900;

		return score;
	}

	private String getEligibleCardType(int score) {

		if (score >= 800)
			return "RUBY";
		else if (score >= 750)
			return "DIAMOND";
		else if (score >= 700)
			return "PLATINUM";
		else if (score >= 650)
			return "GOLD";
		else
			return "SILVER";
	}

	private String downgradeCardIfNeeded(String requested, String eligible) {

		int reqRank = getCardRank(requested);
		int eligibleRank = getCardRank(eligible);

		if (reqRank > eligibleRank) {
			return eligible;
		}

		return requested;
	}

	private int getCardRank(String type) {
		switch (type.toUpperCase()) {
		case "SILVER":
			return 1;
		case "GOLD":
			return 2;
		case "PLATINUM":
			return 3;
		case "DIAMOND":
			return 4;
		case "RUBY":
			return 5;
		default:
			return 1;
		}
	}

	private double getMaxLimitByCardType(String type) {
		switch (type.toUpperCase()) {
		case "SILVER":
			return 50000;
		case "GOLD":
			return 100000;
		case "PLATINUM":
			return 200000;
		case "DIAMOND":
			return 500000;
		case "RUBY":
			return 1000000;
		default:
			return 50000;
		}
	}

	private static class AccountResponse {
		private Long accountId;
		private String status;

		public Long getAccountId() {
			return accountId;
		}

		public void setAccountId(Long accountId) {
			this.accountId = accountId;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}
	}
}
