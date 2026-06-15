package com.example.loanapprovalworkflow.repository;

import com.example.loanapprovalworkflow.entity.Verification;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VerificationRepository extends JpaRepository<Verification, Long> {
}