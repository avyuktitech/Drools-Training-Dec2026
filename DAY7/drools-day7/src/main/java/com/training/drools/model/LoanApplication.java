package com.training.drools.model;

public class LoanApplication {
    private final int id;
    private final int age;
    private final double income;
    private final int creditScore;
    private final double amount;
    private final boolean employed;

    private String decision;   // null until a rule decides
    private String reason;
    private double rate;

    public LoanApplication(int id, int age, double income, int creditScore,
                           double amount, boolean employed) {
        this.id = id; this.age = age; this.income = income;
        this.creditScore = creditScore; this.amount = amount; this.employed = employed;
    }

    public int getId() { return id; }
    public int getAge() { return age; }
    public double getIncome() { return income; }
    public int getCreditScore() { return creditScore; }
    public double getAmount() { return amount; }
    public boolean isEmployed() { return employed; }

    public String getDecision() { return decision; }
    public void setDecision(String decision) { this.decision = decision; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public double getRate() { return rate; }
    public void setRate(double rate) { this.rate = rate; }

    @Override public String toString() {
        return "App#" + id + "[" + decision + "/" + reason + "/" + rate + "]";
    }
}