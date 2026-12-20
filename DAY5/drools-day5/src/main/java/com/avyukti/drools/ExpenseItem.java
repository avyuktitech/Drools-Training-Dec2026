package com.avyukti.drools.model;

public class ExpenseItem {
    private String claimId;
    private String category;
    private double amount;
    private boolean receipt;

    public ExpenseItem(String claimId, String category, double amount, boolean receipt) {
        this.claimId = claimId;
        this.category = category;
        this.amount = amount;
        this.receipt = receipt;
    }

    public String getClaimId() { return claimId; }
    public String getCategory() { return category; }
    public double getAmount() { return amount; }
    public boolean isReceipt() { return receipt; }
}