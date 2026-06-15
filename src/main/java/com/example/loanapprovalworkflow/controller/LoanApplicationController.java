package com.example.loanapprovalworkflow.controller;

import com.example.loanapprovalworkflow.dto.ApprovalRequest;
import com.example.loanapprovalworkflow.dto.LoanApplicationRequest;
import com.example.loanapprovalworkflow.dto.RiskAssessmentRequest;
import com.example.loanapprovalworkflow.dto.VerificationRequest;
import com.example.loanapprovalworkflow.entity.Approval;
import com.example.loanapprovalworkflow.entity.LoanApplication;
import com.example.loanapprovalworkflow.entity.Verification;
import com.example.loanapprovalworkflow.service.LoanApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import com.example.loanapprovalworkflow.entity.AuditLog;

import java.util.List;

@RestController
@RequestMapping("/loanapplication")
@RequiredArgsConstructor
public class LoanApplicationController {

    private final LoanApplicationService loanApplicationService;

    @PostMapping("/submit")
    public LoanApplication submitLoan(@Valid @RequestBody LoanApplicationRequest request) {
        return loanApplicationService.submitLoan(request);
    }
    @GetMapping("/{id}")
    public LoanApplication getLoanById(@PathVariable Long id) {
        return loanApplicationService.getLoanById(id);
    }

    @GetMapping
    public List<LoanApplication> getAllLoans() {
        return loanApplicationService.getAllLoans();
    }

    @PostMapping("/{loanId}/verify")
    public Verification verifyLoan(
            @PathVariable Long loanId,
            @RequestBody VerificationRequest request) {
        return loanApplicationService.verifyLoan(loanId, request);
    }

    @PostMapping("/{loanId}/risk-assessment")
    public LoanApplication riskAssessment(
            @PathVariable Long loanId,
            @RequestBody RiskAssessmentRequest request) {
        return loanApplicationService.riskAssessment(loanId, request);
    }

    @PostMapping("/{loanId}/approve")
    public Approval approveLoan(
            @PathVariable Long loanId,
            @RequestBody ApprovalRequest request) {
        return loanApplicationService.approveLoan(loanId, request);
    }

    @PostMapping("/{loanId}/reject")
    public Approval rejectLoan(
            @PathVariable Long loanId,
            @RequestBody ApprovalRequest request) {
        return loanApplicationService.rejectLoan(loanId, request);
    }
    @GetMapping("/audit-logs")
    public List<AuditLog> getAuditLogs() {
        return loanApplicationService.getAuditLogs();
    }
}