package com.example.loan_application.loan.service;

import com.example.loan_application.loan.client.UserClient;
import com.example.loan_application.loan.dto.LoanApplicationRequestDto;
import com.example.loan_application.loan.dto.LoanApplicationResponseDto;
import com.example.loan_application.loan.dto.UserResponseDto;
import com.example.loan_application.loan.entity.LoanApplication;
import com.example.loan_application.loan.repository.LoanApplicationRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoanApplicationService {

    private final LoanApplicationRepository loanApplicationRepository;
    private final LoanApprovalService loanApprovalService;
    private final UserClient userClient;

    public LoanApplicationService(
            LoanApplicationRepository loanApplicationRepository,
            LoanApprovalService loanApprovalService,
            UserClient userClient) {
        this.loanApplicationRepository = loanApplicationRepository;
        this.loanApprovalService = loanApprovalService;
        this.userClient = userClient;
    }

    public Optional<LoanApplicationResponseDto> applyForLoan(LoanApplicationRequestDto request) {
        Optional<UserResponseDto> userOpt = userClient.getUserById(request.userId());
        if (userOpt.isEmpty()) {
            return Optional.empty();
        }

        LoanApplication loan = new LoanApplication();
        loan.setUserId(request.userId());
        loan.setAmount(request.amount());
        loan.setApproved(loanApprovalService.approveLoan(loan, userOpt.get()));

        LoanApplication saved = loanApplicationRepository.save(loan);
        return Optional.of(toResponseDto(saved));
    }

    public Optional<LoanApplicationResponseDto> getLoanById(Long id) {
        return loanApplicationRepository.findById(id).map(this::toResponseDto);
    }

    private LoanApplicationResponseDto toResponseDto(LoanApplication loan) {
        return new LoanApplicationResponseDto(
                loan.getId(),
                loan.getUserId(),
                loan.getAmount(),
                loan.isApproved()
        );
    }
}
