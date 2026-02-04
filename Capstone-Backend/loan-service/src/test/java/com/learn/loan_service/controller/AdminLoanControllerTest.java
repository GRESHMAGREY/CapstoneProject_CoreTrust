package com.learn.loan_service.controller;

import com.learn.loan_service.model.Loan;
import com.learn.loan_service.service.LoanService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@SpringBootTest
@ActiveProfiles("test")
class AdminLoanControllerTest {

    @Autowired
    private AdminLoanController adminLoanController;

    @MockitoBean
    private LoanService loanService;

    @Test
    void getAllLoans_shouldReturnList() {
        when(loanService.getAllLoans())
                .thenReturn(List.of(new Loan()));

        List<Loan> loans = adminLoanController.getAllLoans();

        assertEquals(1, loans.size());
    }
}

