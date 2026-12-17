package com.example.user_service.dto;

public record UserResponseDto(
        Long id,
        String name,
        String email,
        String address,
        int creditScore,
        double salary
) {
}
