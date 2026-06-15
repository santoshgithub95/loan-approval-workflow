package com.example.loanapprovalworkflow.entity;

import com.example.loanapprovalworkflow.enums.LoanStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String applicantName;

    private String email;

    private String phoneNumber;

    private Double monthlyIncome;

    private Double loanAmount;

    private Integer creditScore;

    private LocalDate applicationDate;

    @Enumerated(EnumType.STRING)
    private LoanStatus status;

    @Version
    private Long version;
}