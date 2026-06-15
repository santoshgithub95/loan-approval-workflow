# Loan Approval Workflow System

# Objective
This project is a Spring Boot backend application for processing loan applications through multiple workflow stages.

# Workflow
SUBMITTED → VERIFIED → RISK_ASSESSMENT / MANUAL_REVIEW → APPROVED / REJECTED

# Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Lombok
- Bean Validation

# Features
- Submit loan application
- Verify customer details
- Risk assessment
- Manual review cases
- Approve or reject loan
- Audit logging
- Duplicate submission handling
- Concurrency control
- Exception handling

# Project Structure
- controller: Handles API requests
- service: Contains business logic
- repository: Communicates with database
- entity: Database tables
- dto: Request body classes
- enums: Loan status values
- exception: Handles errors

## APIs

### Submit Loan
POST /loanapplication/submit

### Get All Loans
GET /loanapplication

### Get Loan By ID
GET /loanapplication/{id}

### Verify Loan
POST /loanapplication/{loanId}/verify

### Risk Assessment
POST /loanapplication/{loanId}/risk-assessment

### Approve Loan
POST /loanapplication/{loanId}/approve

### Reject Loan
POST /loanapplication/{loanId}/reject

### Audit Logs
GET /loanapplication/audit-logs

## Database Tables
- loan_application
- verification
- approval
- audit_log

## How to Run
1. Create MySQL database:
   loan_workflow_db

2. Update database username and password in application.properties.

3. Run the Spring Boot application.

4. Test APIs using Postman.

## Main Purpose
The main purpose of this project is to process loan applications step by step with proper validation, business rules, audit tracking, and safe status transitions.