package com.avyukti.drools.model;

public class Recharge {
    private String customerId;
    private double amount;

    public Recharge(String customerId, double amount) {
        this.customerId = customerId;
        this.amount = amount;
    }

    public String getCustomerId() { return customerId; }
    public double getAmount() { return amount; }
}