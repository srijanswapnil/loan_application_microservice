package com.example.loan_application.loan.service;

import com.example.loan_application.loan.dto.UserResponseDto;
import com.example.loan_application.loan.entity.LoanApplication;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoanApprovalServiceTest {

    private final LoanApprovalService loanApprovalService = new LoanApprovalService();

    @Test
    void approveLoan_returnsTrue_whenCreditScoreSalaryAndAmountMeetCriteria() {
        LoanApplication loan = buildLoan(300000);
        UserResponseDto user = buildUser(720, 40000);

        assertTrue(loanApprovalService.approveLoan(loan, user));
    }

    @Test
    void approveLoan_returnsFalse_whenCreditScoreBelowMinimum() {
        LoanApplication loan = buildLoan(200000);
        UserResponseDto user = buildUser(600, 50000);

        assertFalse(loanApprovalService.approveLoan(loan, user));
    }

    @Test
    void approveLoan_returnsFalse_whenAmountExceedsTenTimesSalary() {
        LoanApplication loan = buildLoan(400000);
        UserResponseDto user = buildUser(750, 30000);

        assertFalse(loanApprovalService.approveLoan(loan, user));
    }

    @Test
    void approveLoan_returnsFalse_whenAmountExceedsMaxCap() {
        LoanApplication loan = buildLoan(600000);
        UserResponseDto user = buildUser(800, 100000);

        assertFalse(loanApprovalService.approveLoan(loan, user));
    }

    private LoanApplication buildLoan(double amount) {
        LoanApplication loan = new LoanApplication();
        loan.setUserId(1L);
        loan.setAmount(amount);
        return loan;
    }

    private UserResponseDto buildUser(int creditScore, double salary) {
        return new UserResponseDto(1L, "Alice", "alice@example.com", "123 Main St", creditScore, salary);
    }
}
