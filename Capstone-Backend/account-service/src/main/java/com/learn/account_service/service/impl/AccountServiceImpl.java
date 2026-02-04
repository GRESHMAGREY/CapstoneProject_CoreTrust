package com.learn.account_service.service.impl;

import com.learn.account_service.enums.AccountStatus;
import com.learn.account_service.exception.ResourceNotFoundException;
import com.learn.account_service.model.Account;
import com.learn.account_service.repository.AccountRepository;
import com.learn.account_service.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

@Service
public class AccountServiceImpl implements AccountService {

	@Autowired
	private AccountRepository accountRepository;

	private String generateAccountNumber() {
		long number = (long) (Math.random() * 9_000_000_00000L) + 1_000_000_00000L;
		return String.valueOf(number);
	}

	@Override
	public Account openAccount(Account account) {

		int age = Period.between(account.getDateOfBirth(), LocalDate.now()).getYears();
		if (age < 18) {
			throw new RuntimeException("Customer must be at least 18 years old");
		}

		if (!Boolean.TRUE.equals(account.getSelfDeclaration())) {
			throw new RuntimeException("Income self-declaration must be accepted");
		}

		account.setStatus(AccountStatus.PENDING);

		account.setAccountNumber(generateAccountNumber());

		return accountRepository.save(account);
	}

	@Override
	public Account viewAccount(Long accountId) {
		return accountRepository.findById(accountId)
				.orElseThrow(() -> new ResourceNotFoundException("Account not found"));
	}

	@Override
	public Account updateAccountStatus(Long accountId, AccountStatus status) {
		Account account = viewAccount(accountId);
		account.setStatus(status);
		return accountRepository.save(account);
	}

	@Override
	public List<Account> getAllAccounts() {
		return accountRepository.findAll();
	}

	@Override
	public Account viewAccountByCustomerId(Long customerId) {
		return accountRepository.findByCustomerId(customerId)
				.orElseThrow(() -> new ResourceNotFoundException("Account not found"));
	}

	@Override
	public Account updateAccount(Long accountId, Account updatedAccount) {

		Account account = viewAccount(accountId);

		if (account.getStatus() != AccountStatus.APPROVED) {
			throw new RuntimeException("Profile update allowed only for approved accounts");
		}

		account.setFullName(updatedAccount.getFullName());
		account.setEmail(updatedAccount.getEmail());
		account.setMobile(updatedAccount.getMobile());

		return accountRepository.save(account);
	}
}
