package com.training.loan.model;

public class Payment {

    private String loanId;  // Unique identifier for the loan account
    private int emiNumber;  // The EMI number for this payment
    private String status;  // The status of this payment (e.g., PAID, PENDING, LATE)

    public Payment() {
    }

    public Payment(String loanId, int emiNumber, String status) {
        this.loanId = loanId;
        this.emiNumber = emiNumber;
        this.status = status;
    }

    public String getLoanId() { return loanId; }
    public void setLoanId(String loanId) { this.loanId = loanId; }

    public int getEmiNumber() { return emiNumber; }
    public void setEmiNumber(int emiNumber) { this.emiNumber = emiNumber; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}