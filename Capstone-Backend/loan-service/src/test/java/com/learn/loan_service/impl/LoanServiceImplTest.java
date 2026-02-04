package com.learn.loan_service.impl;

import com.learn.loan_service.enums.LoanType;
import com.learn.loan_service.model.Loan;
import com.learn.loan_service.repository.LoanRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.reactive.function.client.WebClient;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoanServiceImplTest {

    @Mock
    private LoanRepository loanRepository;

    @Mock
    private WebClient.Builder webClientBuilder;

    @Mock
    private WebClient webClient;

    @InjectMocks
    private LoanServiceImpl loanService;

    @BeforeEach
    void setup() {
        when(webClientBuilder.build()).thenReturn(webClient);
    }

    private Loan validLoan() {
        Loan loan = new Loan();
        loan.setAccountId(1L);
        loan.setFullName("Muskan");
        loan.setLoanAmount(500000.0);
        loan.setMonthlyIncome(50000.0);
        loan.setEmi(15000.0);
        loan.setTenure(36);
        loan.setLoanType(LoanType.PERSONAL);
        loan.setSelfDeclarationAccepted(true);
        loan.setStatus("PENDING");
        return loan;
    }

    @Test
    void applyLoan_shouldFailWhenAccountIdMissing() {
        Loan loan = validLoan();
        loan.setAccountId(null);

        assertThrows(RuntimeException.class,
                () -> loanService.applyLoan(loan));
    }

    @Test
    void getLoansByAccount_shouldReturnList() {

        when(loanRepository.findByAccountId(1L))
                .thenReturn(java.util.List.of(validLoan()));

        assertEquals(1,
                loanService.getLoansByAccount(1L).size());
    }
}
