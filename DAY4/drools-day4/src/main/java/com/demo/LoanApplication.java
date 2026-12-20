package com.demo;
 
public class LoanApplication {
    private String id;               // L101 - Unique ID for the loan application
    private String applicantName;    // Ramesh 
    private double amount;
    private double rate;          // annual %
    private int tenureMonths;
    private double emi;
    private String band;   //LOW, MEDIUM, HIGH
 
    public LoanApplication(String id, String applicantName, double amount, double rate, int tenureMonths) {
        this.id = id; this.applicantName = applicantName; this.amount = amount;
        this.rate = rate; this.tenureMonths = tenureMonths;
    }
    public String getId() { return id; }
    public String getApplicantName() { return applicantName; }
    public double getAmount() { return amount; }
    public double getRate() { return rate; }
    public int getTenureMonths() { return tenureMonths; }
    public double getEmi() { return emi; }
    public void setEmi(double emi) { this.emi = emi; } // monthly payment
    public String getBand() { return band; }           // LOW, MEDIUM, HIGH
    public void setBand(String band) { this.band = band; }
 
    @Override public String toString() {               // Loan(L101 Ramesh amount=100000.0 rate=10.0% months=12 emi=8791.59 band=MEDIUM)
        return "Loan(" + id + " " + applicantName + " amount=" + amount + " rate=" + rate
                + "% months=" + tenureMonths + " emi=" + emi + " band=" + band + ")";
    }
}
