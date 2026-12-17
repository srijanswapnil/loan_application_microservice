package com.example.loan_application.loan.controller;

import com.example.loan_application.loan.dto.LoanApplicationRequestDto;
import com.example.loan_application.loan.dto.LoanApplicationResponseDto;
import com.example.loan_application.loan.service.LoanApplicationService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class LoanApplicationControllerTest {

    @Mock
    private LoanApplicationService loanApplicationService;

    @InjectMocks
    private LoanApplicationController controller;

    @Test
    void applyForLoan_returnsCreated_whenUserExists() {
        LoanApplicationRequestDto request = new LoanApplicationRequestDto(1L, 250000);
        LoanApplicationResponseDto responseDto = new LoanApplicationResponseDto(10L, 1L, 250000, true);

        when(loanApplicationService.applyForLoan(request)).thenReturn(Optional.of(responseDto));

        ResponseEntity<LoanApplicationResponseDto> response = controller.applyForLoan(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals(responseDto, response.getBody());
    }

    @Test
    void applyForLoan_returnsNotFound_whenUserDoesNotExist() {
        LoanApplicationRequestDto request = new LoanApplicationRequestDto(99L, 250000);
        when(loanApplicationService.applyForLoan(request)).thenReturn(Optional.empty());

        ResponseEntity<LoanApplicationResponseDto> response = controller.applyForLoan(request);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}
