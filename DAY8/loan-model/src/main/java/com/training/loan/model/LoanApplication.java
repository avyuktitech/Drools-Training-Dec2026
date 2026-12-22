package com.training.loan.model;

public class LoanApplication {

    private String applicationId;
    private int age;
    private double monthlyIncome;
    private double existingEmi;
    private double loanAmount;
    private int tenureMonths;
    private int creditScore;

    public LoanApplication() {
    }

    public LoanApplication(String applicationId, int age, double monthlyIncome, double existingEmi,
                           double loanAmount, int tenureMonths, int creditScore) {
        this.applicationId = applicationId;
        this.age = age;
        this.monthlyIncome = monthlyIncome;
        this.existingEmi = existingEmi;
        this.loanAmount = loanAmount;
        this.tenureMonths = tenureMonths;
        this.creditScore = creditScore;
    }

    public String getApplicationId() { return applicationId; }
    public void setApplicationId(String applicationId) { this.applicationId = applicationId; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public double getMonthlyIncome() { return monthlyIncome; }
    public void setMonthlyIncome(double monthlyIncome) { this.monthlyIncome = monthlyIncome; }

    public double getExistingEmi() { return existingEmi; }
    public void setExistingEmi(double existingEmi) { this.existingEmi = existingEmi; }

    public double getLoanAmount() { return loanAmount; }
    public void setLoanAmount(double loanAmount) { this.loanAmount = loanAmount; }

    public int getTenureMonths() { return tenureMonths; }
    public void setTenureMonths(int tenureMonths) { this.tenureMonths = tenureMonths; }

    public int getCreditScore() { return creditScore; }
    public void setCreditScore(int creditScore) { this.creditScore = creditScore; }

    /** Share of income used by existing EMIs plus the new principal instalment (interest ignored). */
    public double getObligationRatio() {
        return (existingEmi + loanAmount / tenureMonths) / monthlyIncome;
    }
}