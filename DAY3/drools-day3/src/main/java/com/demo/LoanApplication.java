package com.demo;
 
import java.util.ArrayList;
import java.util.List;
 
public class LoanApplication {
    private String id;
    private String applicantName;
    private double amount;
    private int tenureMonths;
    private String status = "NEW";   // NEW, VALID, INVALID, REJECTED, PRICED, OFFERED
    private double baseRate;
    private double premium;
    private double discount;
    private double finalRate;
    private double emi;
    private List<String> notes = new ArrayList<>();
 
    public LoanApplication(String id, String applicantName, double amount, int tenureMonths) {
        this.id = id; this.applicantName = applicantName; this.amount = amount; this.tenureMonths = tenureMonths;
    }
    public String getId() { return id; }
    public String getApplicantName() { return applicantName; }
    public double getAmount() { return amount; }
    public int getTenureMonths() { return tenureMonths; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public double getBaseRate() { return baseRate; }
    public void setBaseRate(double baseRate) { this.baseRate = baseRate; }
    public double getPremium() { return premium; }
    public void setPremium(double premium) { this.premium = premium; }
    public double getDiscount() { return discount; }
    public void setDiscount(double discount) { this.discount = discount; }
    public double getFinalRate() { return finalRate; }
    public void setFinalRate(double finalRate) { this.finalRate = finalRate; }
    public double getEmi() { return emi; }
    public void setEmi(double emi) { this.emi = emi; }
    public List<String> getNotes() { return notes; }
}
