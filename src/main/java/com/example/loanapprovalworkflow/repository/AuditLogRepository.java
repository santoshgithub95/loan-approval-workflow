package com.example.loanapprovalworkflow.repository;

import com.example.loanapprovalworkflow.entity.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditLogRepository extends JpaRepository<AuditLog, Long> {
}