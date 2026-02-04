package com.learn.loan_service.impl;

import com.learn.loan_service.model.Loan;
import com.learn.loan_service.repository.LoanRepository;
import com.learn.loan_service.service.LoanService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
@Slf4j
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepository;
    private final WebClient webClient;

    public LoanServiceImpl(
            LoanRepository loanRepository,
            WebClient.Builder webClientBuilder
    ) {
        this.loanRepository = loanRepository;
        this.webClient = webClientBuilder.build();
    }

    @Override
    public Loan applyLoan(Loan loan) {

      
        if (loan.getAccountId() == null) {
            throw new RuntimeException("Account ID is required");
        }

   
        if (!Boolean.TRUE.equals(loan.getSelfDeclarationAccepted())) {
            throw new RuntimeException("Self declaration must be accepted");
        }


        AccountResponse account = webClient
                .get()
                .uri("http://ACCOUNT-SERVICE/accounts/internal/{accountId}", loan.getAccountId())
                .retrieve()
                .bodyToMono(AccountResponse.class)
                .block();

        if (account == null) {
            throw new RuntimeException("Account not found");
        }

        if (!"APPROVED".equalsIgnoreCase(account.getStatus())) {
            throw new RuntimeException("Account not approved");
        }

        double maxAllowedEmi = loan.getMonthlyIncome() * 0.40;
        if (loan.getEmi() > maxAllowedEmi) {
            throw new RuntimeException("EMI exceeds 40% of monthly income");
        }

        loan.setStatus("PENDING");
        return loanRepository.save(loan);
    }

    @Override
    public Loan getLoanById(Long loanId) {
        return loanRepository.findById(loanId).orElse(null);
    }

    @Override
    public List<Loan> getLoansByAccount(Long accountId) {
        return loanRepository.findByAccountId(accountId);
    }

    @Override
    public Loan updateLoanStatus(Long loanId, String status) {
        Loan loan = loanRepository.findById(loanId).orElse(null);
        if (loan != null) {
            loan.setStatus(status);
            return loanRepository.save(loan);
        }
        return null;
    }

    @Override
    public List<Loan> getAllLoans() {
        return loanRepository.findAll();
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

