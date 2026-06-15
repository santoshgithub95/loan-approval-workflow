package com.example.loanapprovalworkflow.repository;

import com.example.loanapprovalworkflow.entity.Approval;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApprovalRepository extends JpaRepository<Approval, Long> {
}