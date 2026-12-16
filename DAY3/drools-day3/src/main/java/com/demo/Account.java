package com.demo;
 
public class Account {
    private String id;
    private String ownerName;    // joins to Customer.name
    private String type;         // SAVINGS, CURRENT, FD, LOAN
    private double balance;
 
    public Account(String id, String ownerName, String type, double balance) {
        this.id = id; this.ownerName = ownerName; this.type = type; this.balance = balance;
    }
    public String getId() { return id; }
    public String getOwnerName() { return ownerName; }
    public String getType() { return type; }
    public double getBalance() { return balance; }
    public void setBalance(double balance) { this.balance = balance; }
 
    @Override public String toString() { return "Account(" + id + " " + ownerName + " " + type + " " + balance + ")"; }
}
