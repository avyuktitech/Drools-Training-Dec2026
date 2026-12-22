package com.training.loan.model;

import java.util.ArrayList;
import java.util.List;

public class LoanDecision {

    private String applicationId;
    private String status = "PENDING";
    private double interestRate = 0.0;
    private List<String> reasons = new ArrayList<>();

    public LoanDecision() {
    }

    public LoanDecision(String applicationId) {
        this.applicationId = applicationId;
    }

    public String getApplicationId() { return applicationId; }
    public void setApplicationId(String applicationId) { this.applicationId = applicationId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    public List<String> getReasons() { return reasons; }

    public void addReason(String reason) {
        reasons.add(reason);
    }

    @Override
    public String toString() {
        return applicationId + " -> " + status + ", rate=" + interestRate + ", reasons=" + reasons;
    }
}