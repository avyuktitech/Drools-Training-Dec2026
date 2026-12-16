package com.training.bank.model;

/** A deposit or withdrawal. Rules move status NEW -> APPROVED / REJECTED. */
public class Transaction {
    private final String id;
    private final String accountNo;
    private final String type;            // DEPOSIT or WITHDRAW
    private final double amount;
    private final String country;         // where the transaction happened
    private final int hour;               // 0-23
    private String status = "NEW";
    private String reason = "";
    private boolean applied = false;      // true once the balance was updated

    public Transaction(String id, String accountNo, String type, double amount, String country, int hour) {
        this.id = id;
        this.accountNo = accountNo;
        this.type = type;
        this.amount = amount;
        this.country = country;
        this.hour = hour;
    }

    public String getId() { return id; }
    public String getAccountNo() { return accountNo; }
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public String getCountry() { return country; }
    public int getHour() { return hour; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public boolean isApplied() { return applied; }
    public void setApplied(boolean applied) { this.applied = applied; }

    @Override public String toString() {
        return String.format("%s %s %-8s %,10.0f -> %-8s %s", id, accountNo, type, amount, status, reason);
    }
}