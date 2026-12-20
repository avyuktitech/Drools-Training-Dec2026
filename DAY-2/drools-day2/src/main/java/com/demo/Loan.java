package com.demo;

import java.util.ArrayList;
import java.util.List;

public class Loan {
    private String name;              // applicant name
    private int amount;
    private String status = "NEW";
    private int discount;
    private double rate;
    private String offer;
    private List<String> reasons = new ArrayList<>();

    public Loan(String name, int amount) { this.name = name; this.amount = amount; }

    public String getName() { return name; }
    public int getAmount() { return amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public int getDiscount() { return discount; }
    public void setDiscount(int discount) { this.discount = discount; }
    public double getRate() { return rate; }
    public void setRate(double rate) { this.rate = rate; }
    public String getOffer() { return offer; }
    public void setOffer(String offer) { this.offer = offer; }
    public List<String> getReasons() { return reasons; }

    @Override public String toString() {
        return name + " loan: " + status + " " + reasons + " rate=" + rate
                + " discount=" + discount + " offer=" + offer;
    }
}