package com.training.bank.model;

/** A bank account. Rules update balance, dailyWithdrawn and status. */
public class Account {
    private final String accountNo;
    private final String customerId;
    private final String type;            // SAVINGS or CURRENT
    private final String homeCountry;
    private double balance;
    private double dailyWithdrawn;
    private String status = "ACTIVE";     // ACTIVE or FROZEN

    public Account(String accountNo, String customerId, String type, String homeCountry, double balance) {
        this.accountNo = accountNo;
        this.customerId = customerId;
        this.type = type;
        this.homeCountry = homeCountry;
        this.balance = balance;
    }

    public String getAccountNo() { return accountNo; }
    public String getCustomerId() { return customerId; }
    public String getType() { return type; }
    public String getHomeCountry() { return homeCountry; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
    public double getDailyWithdrawn() { return dailyWithdrawn; }
    public void setDailyWithdrawn(double dailyWithdrawn) { this.dailyWithdrawn = dailyWithdrawn; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override public String toString() {
        return String.format("%s %-7s balance=%,.0f daily=%,.0f %s", accountNo, type, balance, dailyWithdrawn, status);
    }
}