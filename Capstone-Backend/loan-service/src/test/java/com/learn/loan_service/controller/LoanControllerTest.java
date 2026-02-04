package com.learn.loan_service.controller;

import com.learn.loan_service.enums.LoanType;
import com.learn.loan_service.model.Loan;
import com.learn.loan_service.service.LoanService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
@ActiveProfiles("test")
class LoanControllerTest {

    @Autowired
    private LoanController loanController;

    @MockitoBean
    private LoanService loanService;

    private Loan sampleLoan() {
        Loan loan = new Loan();
        loan.setLoanId(1L);
        loan.setAccountId(10L);
        loan.setFullName("Muskan");
        loan.setLoanAmount(500000.0);
        loan.setEmi(15000.0);
        loan.setTenure(36);
        loan.setLoanType(LoanType.PERSONAL);
        loan.setStatus("PENDING");
        return loan;
    }

    @Test
    void applyLoan_shouldReturnLoan() {
        when(loanService.applyLoan(any()))
                .thenReturn(sampleLoan());

        Loan response = loanController.applyLoan(sampleLoan());

        assertNotNull(response);
        assertEquals("PENDING", response.getStatus());
    }
}

