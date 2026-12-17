package com.example.loan_application.loan.service;

import com.example.loan_application.loan.dto.UserResponseDto;
import com.example.loan_application.loan.entity.LoanApplication;
import org.springframework.stereotype.Service;

@Service
public class LoanApprovalService {

    private static final int MIN_CREDIT_SCORE = 650;
    private static final double MAX_LOAN_AMOUNT = 500000;
    private static final double MAX_SALARY_MULTIPLIER = 10;

    public boolean approveLoan(LoanApplication loanApplication, UserResponseDto user) {
        if (user == null || user.creditScore() < MIN_CREDIT_SCORE || user.salary() <= 0) {
            return false;
        }
        double requestedAmount = loanApplication.getAmount();
        return requestedAmount <= MAX_LOAN_AMOUNT
                && requestedAmount <= user.salary() * MAX_SALARY_MULTIPLIER;
    }
}
