package com.example.loanapprovalworkflow.service;

import com.example.loanapprovalworkflow.dto.ApprovalRequest;
import com.example.loanapprovalworkflow.dto.LoanApplicationRequest;
import com.example.loanapprovalworkflow.dto.RiskAssessmentRequest;
import com.example.loanapprovalworkflow.dto.VerificationRequest;
import com.example.loanapprovalworkflow.entity.*;
import com.example.loanapprovalworkflow.enums.LoanStatus;
import com.example.loanapprovalworkflow.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanApplicationService {

    private final LoanApplicationRepository loanApplicationRepository;
    private final VerificationRepository verificationRepository;
    private final ApprovalRepository approvalRepository;
    private final AuditLogRepository auditLogRepository;

    @Transactional

    public LoanApplication submitLoan(LoanApplicationRequest request) {

        loanApplicationRepository.findByEmailAndLoanAmount(
                request.getEmail(),
                request.getLoanAmount()
        ).ifPresent(existingLoan -> {
            throw new RuntimeException("Duplicate loan application already submitted");
        });

        LoanApplication loan = LoanApplication.builder()
                .applicantName(request.getApplicantName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .monthlyIncome(request.getMonthlyIncome())
                .loanAmount(request.getLoanAmount())
                .creditScore(request.getCreditScore())
                .applicationDate(LocalDate.now())
                .status(LoanStatus.SUBMITTED)
                .build();

        LoanApplication savedLoan = loanApplicationRepository.save(loan);

        saveAudit(savedLoan.getId(), null, LoanStatus.SUBMITTED.name(),
                "LOAN_SUBMITTED", "Loan application submitted");

        return savedLoan;
    }

    public LoanApplication getLoanById(Long id) {
        return loanApplicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("applicant details not found with this id: " + id));
    }

    public List<LoanApplication> getAllLoans() {
        return loanApplicationRepository.findAll();
    }

    @Transactional
    public Verification verifyLoan(Long loanId, VerificationRequest request) {
        LoanApplication loan = getLoanById(loanId);

        if (loan.getStatus() != LoanStatus.SUBMITTED) {
            throw new RuntimeException("User details already be verified");
        }

        LoanStatus previousStatus = loan.getStatus();

        Verification verification = Verification.builder()
                .identityVerified(request.getIdentityVerified())
                .incomeVerified(request.getIncomeVerified())
                .remarks(request.getRemarks())
                .verificationDate(LocalDate.now())
                .loanApplication(loan)
                .build();

        if (Boolean.TRUE.equals(request.getIdentityVerified())
                && Boolean.TRUE.equals(request.getIncomeVerified())) {
            loan.setStatus(LoanStatus.VERIFIED);
        } else {
            loan.setStatus(LoanStatus.REJECTED);
        }

        loanApplicationRepository.save(loan);

        saveAudit(loan.getId(), previousStatus.name(), loan.getStatus().name(),
                "VERIFICATION_COMPLETED", request.getRemarks());

        return verificationRepository.save(verification);
    }

    @Transactional
    public LoanApplication riskAssessment(Long loanId, RiskAssessmentRequest request) {
        LoanApplication loan = getLoanById(loanId);

        if (loan.getStatus() != LoanStatus.VERIFIED) {
            throw new RuntimeException("Only VERIFIED loan Users Move  for risk assessment");
        }

        LoanStatus previousStatus = loan.getStatus();

        if (loan.getCreditScore() >= 700 && loan.getMonthlyIncome() >= 30000) {
            loan.setStatus(LoanStatus.RISK_ASSESSMENT);
        } else {
            loan.setStatus(LoanStatus.REJECTED);
        }

        LoanApplication savedLoan = loanApplicationRepository.save(loan);

        saveAudit(loan.getId(), previousStatus.name(), loan.getStatus().name(),
                "RISK_ASSESSMENT_COMPLETED", request.getRemarks());

        return savedLoan;
    }

    @Transactional
    public Approval approveLoan(Long loanId, ApprovalRequest request) {
        LoanApplication loan = getLoanById(loanId);

        if (loan.getStatus() != LoanStatus.RISK_ASSESSMENT) {
            throw new RuntimeException("Only RISK_ASSESSMENT loan can be approved");
        }

        LoanStatus previousStatus = loan.getStatus();

        loan.setStatus(LoanStatus.APPROVED);
        loanApplicationRepository.save(loan);

        Approval approval = Approval.builder()
                .decision("APPROVED")
                .decisionBy(request.getDecisionBy())
                .remarks(request.getRemarks())
                .decisionDate(LocalDate.now())
                .loanApplication(loan)
                .build();

        saveAudit(loan.getId(), previousStatus.name(), LoanStatus.APPROVED.name(),
                "LOAN_APPROVED", request.getRemarks());

        return approvalRepository.save(approval);
    }

    @Transactional
    public Approval rejectLoan(Long loanId, ApprovalRequest request) {
        LoanApplication loan = getLoanById(loanId);

        if (loan.getStatus() != LoanStatus.RISK_ASSESSMENT) {
            throw new RuntimeException("Only RISK_ASSESSMENT loan can be rejected");
        }

        LoanStatus previousStatus = loan.getStatus();

        loan.setStatus(LoanStatus.REJECTED);
        loanApplicationRepository.save(loan);

        Approval approval = Approval.builder()
                .decision("REJECTED")
                .decisionBy(request.getDecisionBy())
                .remarks(request.getRemarks())
                .decisionDate(LocalDate.now())
                .loanApplication(loan)
                .build();

        saveAudit(loan.getId(), previousStatus.name(), LoanStatus.REJECTED.name(),
                "LOAN_REJECTED", request.getRemarks());

        return approvalRepository.save(approval);
    }

    public List<AuditLog> getAuditLogs() {
        return auditLogRepository.findAll();
    }

    private void saveAudit(Long loanId, String previousStatus, String newStatus,
                           String action, String remarks) {

        AuditLog auditLog = AuditLog.builder()
                .loanId(loanId)
                .previousStatus(previousStatus)
                .newStatus(newStatus)
                .action(action)
                .remarks(remarks)
                .createdAt(LocalDateTime.now())
                .build();

        auditLogRepository.save(auditLog);
    }
}