package com.example.loan_application.loan.dto;

public record LoanApplicationResponseDto(
        Long id,
        Long userId,
        double amount,
        boolean approved
) {}
