package com.example.loan_application.loan.service;

import com.example.loan_application.loan.client.UserClient;
import com.example.loan_application.loan.dto.LoanApplicationRequestDto;
import com.example.loan_application.loan.dto.LoanApplicationResponseDto;
import com.example.loan_application.loan.dto.UserResponseDto;
import com.example.loan_application.loan.entity.LoanApplication;
import com.example.loan_application.loan.repository.LoanApplicationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoanApplicationServiceTest {

    @Mock
    private LoanApplicationRepository loanApplicationRepository;

    @Mock
    private LoanApprovalService loanApprovalService;

    @Mock
    private UserClient userClient;

    @InjectMocks
    private LoanApplicationService loanApplicationService;

    @Test
    void applyForLoan_savesAndReturnsDto_whenUserExists() {
        LoanApplicationRequestDto request = new LoanApplicationRequestDto(1L, 250000);
        UserResponseDto user = new UserResponseDto(1L, "Alice", "alice@example.com", "123 Main St", 750, 50000);
        LoanApplication saved = new LoanApplication();
        saved.setId(10L);
        saved.setUserId(1L);
        saved.setAmount(250000);
        saved.setApproved(true);

        when(userClient.getUserById(1L)).thenReturn(Optional.of(user));
        when(loanApprovalService.approveLoan(any(LoanApplication.class), eq(user))).thenReturn(true);
        when(loanApplicationRepository.save(any(LoanApplication.class))).thenReturn(saved);

        Optional<LoanApplicationResponseDto> result = loanApplicationService.applyForLoan(request);

        assertTrue(result.isPresent());
        assertEquals(10L, result.get().id());
        assertEquals(1L, result.get().userId());
        assertTrue(result.get().approved());
        verify(loanApplicationRepository).save(any(LoanApplication.class));
    }

    @Test
    void applyForLoan_returnsEmpty_whenUserDoesNotExist() {
        LoanApplicationRequestDto request = new LoanApplicationRequestDto(99L, 250000);
        when(userClient.getUserById(99L)).thenReturn(Optional.empty());

        Optional<LoanApplicationResponseDto> result = loanApplicationService.applyForLoan(request);

        assertTrue(result.isEmpty());
        verify(loanApplicationRepository, never()).save(any());
    }
}
