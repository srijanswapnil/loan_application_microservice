package com.example.loan_application.loan.dto;

public record UserResponseDto(
        Long id,
        String name,
        String email,
        String address,
        int creditScore,
        double salary
) {}
