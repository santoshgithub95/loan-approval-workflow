package com.example.loanapprovalworkflow.repository;

import com.example.loanapprovalworkflow.entity.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {

    Optional<LoanApplication> findByEmailAndLoanAmount(String email, Double loanAmount);
}