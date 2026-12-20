package com.training.loan.support;

import com.training.loan.model.LoanApplication;

/** Test data builder: defaults describe a clean, approvable applicant. */
public class LoanApplicationBuilder {

    private String id = "APP-001";
    private int age = 35;
    private double annualIncome = 80_000;
    private int creditScore = 720;
    private double loanAmount = 200_000;
    private String employmentType = "SALARIED";

    public static LoanApplicationBuilder aLoanApplication() {
        return new LoanApplicationBuilder();
    }

    public LoanApplicationBuilder withId(String id) { this.id = id; return this; }
    public LoanApplicationBuilder withAge(int age) { this.age = age; return this; }
    public LoanApplicationBuilder withAnnualIncome(double v) { this.annualIncome = v; return this; }
    public LoanApplicationBuilder withCreditScore(int v) { this.creditScore = v; return this; }
    public LoanApplicationBuilder withLoanAmount(double v) { this.loanAmount = v; return this; }
    public LoanApplicationBuilder withEmploymentType(String v) { this.employmentType = v; return this; }

    public LoanApplication build() {
        LoanApplication a = new LoanApplication();
        a.setId(id);
        a.setAge(age);
        a.setAnnualIncome(annualIncome);
        a.setCreditScore(creditScore);
        a.setLoanAmount(loanAmount);
        a.setEmploymentType(employmentType);
        return a;
    }
}