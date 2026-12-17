package com.example.user_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record UserRequestDto(
        @NotBlank String name,
        @NotBlank @Email String email,
        @NotBlank String address,
        @Min(300) @Max(900) int creditScore,
        @Positive double salary
) {
}
