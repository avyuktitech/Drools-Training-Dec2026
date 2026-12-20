package com.training.bank.model;

/** A loan application. Rules set status, reason and interestRate. */
public class LoanApplication {
    private final String applicant;
    private final int age;
    private final boolean kycVerified;
    private final double monthlyIncome;
    private final int creditScore;
    private final double amount;
    private final int tenureMonths;
    private final double existingEmi;
    private String status = "PENDING";    // PENDING, APPROVED, REJECTED, REFERRED
    private String reason = "";
    private double interestRate = 0;      // percent per year, set by pricing rules

    public LoanApplication(String applicant, int age, boolean kycVerified, double monthlyIncome,
                           int creditScore, double amount, int tenureMonths, double existingEmi) {
        this.applicant = applicant;
        this.age = age;
        this.kycVerified = kycVerified;
        this.monthlyIncome = monthlyIncome;
        this.creditScore = creditScore;
        this.amount = amount;
        this.tenureMonths = tenureMonths;
        this.existingEmi = existingEmi;
    }

    /** Simplified EMI burden: (existing EMI + principal / tenure) as a share of monthly income. */
    public double getEmiBurden() { return (existingEmi + amount / tenureMonths) / monthlyIncome; }
    /** Requested amount as a multiple of monthly income. */
    public double getLoanToIncome() { return amount / monthlyIncome; }

    public String getApplicant() { return applicant; }
    public int getAge() { return age; }
    public boolean isKycVerified() { return kycVerified; }
    public double getMonthlyIncome() { return monthlyIncome; }
    public int getCreditScore() { return creditScore; }
    public double getAmount() { return amount; }
    public int getTenureMonths() { return tenureMonths; }
    public double getExistingEmi() { return existingEmi; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    @Override public String toString() {
        return String.format("%-8s %-9s %5s  %s", applicant, status,
                interestRate > 0 ? interestRate + "%" : "-", reason);
    }
}