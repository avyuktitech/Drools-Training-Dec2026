package com.training.loan.model;

public class LoanApplication {

    private String id;
    private int age;
    private double annualIncome;
    private int creditScore;
    private double loanAmount;
    private String employmentType;
    private String status = "NEW";
    private String reason;
    private double interestRate;
    private boolean flagged;

    public LoanApplication() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public double getAnnualIncome() { return annualIncome; }
    public void setAnnualIncome(double annualIncome) { this.annualIncome = annualIncome; }

    public int getCreditScore() { return creditScore; }
    public void setCreditScore(int creditScore) { this.creditScore = creditScore; }

    public double getLoanAmount() { return loanAmount; }
    public void setLoanAmount(double loanAmount) { this.loanAmount = loanAmount; }

    public String getEmploymentType() { return employmentType; }
    public void setEmploymentType(String employmentType) { this.employmentType = employmentType; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public double getInterestRate() { return interestRate; }
    public void setInterestRate(double interestRate) { this.interestRate = interestRate; }

    public boolean isFlagged() { return flagged; }
    public void setFlagged(boolean flagged) { this.flagged = flagged; }

    @Override
    public String toString() {
        return "LoanApplication[" + id + ", age=" + age + ", income=" + annualIncome
                + ", credit=" + creditScore + ", loan=" + loanAmount
                + ", emp=" + employmentType + ", status=" + status
                + ", reason=" + reason + ", rate=" + interestRate
                + ", flagged=" + flagged + "]";
    }
}