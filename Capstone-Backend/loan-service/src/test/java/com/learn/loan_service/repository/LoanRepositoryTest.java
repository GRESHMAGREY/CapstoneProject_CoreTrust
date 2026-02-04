package com.learn.loan_service.repository;

import com.learn.loan_service.enums.LoanType;
import com.learn.loan_service.model.Loan;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class LoanRepositoryTest {

    @Autowired
    private LoanRepository loanRepository;

    @Test
    void findByAccountId_shouldWork() {
        Loan loan = new Loan();
        loan.setAccountId(1L);
        loan.setFullName("Muskan");
        loan.setLoanAmount(100000.0);
        loan.setEmi(3000.0);
        loan.setTenure(24);
        loan.setLoanType(LoanType.PERSONAL);
        loan.setStatus("PENDING");

        loanRepository.save(loan);

        assertFalse(loanRepository.findByAccountId(1L).isEmpty());
    }
}

