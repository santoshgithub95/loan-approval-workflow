package com.example.loanapprovalworkflow.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VerificationRequest {

    private Boolean identityVerified;
    private Boolean incomeVerified;
    private String remarks;
}