package com.example.loan_application.loan.dto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


public record LoanApplicationRequestDto(
        @NotNull Long userId,
        @Positive double amount
){}
