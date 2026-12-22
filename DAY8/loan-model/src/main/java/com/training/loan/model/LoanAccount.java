package com.training.loan.model;

public class LoanAccount {

    private String loanId;    // Unique identifier for the loan account
    private String state = "REGULAR";        // Current state of the loan account (e.g., REGULAR, DELINQUENT, CLOSED)

    public LoanAccount() {
    }

    public LoanAccount(String loanId) {
        this.loanId = loanId;
    }

    public String getLoanId() { return loanId; }
    public void setLoanId(String loanId) { this.loanId = loanId; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
}