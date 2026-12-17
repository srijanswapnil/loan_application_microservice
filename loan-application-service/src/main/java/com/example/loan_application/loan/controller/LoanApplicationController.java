package com.example.loan_application.loan.controller;

import com.example.loan_application.loan.dto.LoanApplicationRequestDto;
import com.example.loan_application.loan.dto.LoanApplicationResponseDto;
import com.example.loan_application.loan.service.LoanApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/loans")
public class LoanApplicationController {

    private final LoanApplicationService loanApplicationService;

    public LoanApplicationController(LoanApplicationService loanApplicationService) {
        this.loanApplicationService = loanApplicationService;
    }

    @PostMapping
    public ResponseEntity<LoanApplicationResponseDto> applyForLoan(
            @Valid @RequestBody LoanApplicationRequestDto request) {
        return loanApplicationService.applyForLoan(request)
                .map(saved -> ResponseEntity.status(201).body(saved))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LoanApplicationResponseDto> getLoanById(@PathVariable Long id) {
        return loanApplicationService.getLoanById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
