package com.example.loanapprovalworkflow.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApprovalRequest {

    private String decisionBy;
    private String remarks;
}