package com.learn.loan_service.controller;

import com.learn.loan_service.repository.LoanRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@SpringBootTest
@ActiveProfiles("test")
class AdminLoanStatsControllerTest {

    @Autowired
    private AdminLoanStatsController controller;

    @MockitoBean
    private LoanRepository loanRepository;

    @Test
    void getLoanStats_shouldReturnStats() {
        when(loanRepository.count()).thenReturn(5L);
        when(loanRepository.countByStatus("PENDING")).thenReturn(2L);

        Map<String, Long> stats = controller.getLoanStats();

        assertEquals(5L, stats.get("totalLoans"));
        assertEquals(2L, stats.get("pendingLoans"));
    }
}
