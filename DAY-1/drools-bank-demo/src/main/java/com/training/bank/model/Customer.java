package com.training.bank.model;

import java.util.ArrayList;
import java.util.List;

/** A bank customer. Used as a fact in loan, offer and cookbook rules. */
public class Customer {
    private final String id;
    private final String name;
    private final int age;
    private final String country;
    private final boolean kycVerified;
    private final double monthlyIncome;
    private final int creditScore;
    private String segment = "STANDARD";          // STANDARD, PREMIUM, PRIVATE (set by rules)
    private List<String> tags = new ArrayList<>();

    public Customer(String id, String name, int age, String country,
                    boolean kycVerified, double monthlyIncome, int creditScore) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.country = country;
        this.kycVerified = kycVerified;
        this.monthlyIncome = monthlyIncome;
        this.creditScore = creditScore;
    }

    public Customer withTags(String... t) { this.tags = new ArrayList<>(List.of(t)); return this; }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getCountry() { return country; }
    public boolean isKycVerified() { return kycVerified; }
    public double getMonthlyIncome() { return monthlyIncome; }
    public int getCreditScore() { return creditScore; }
    public String getSegment() { return segment; }
    public void setSegment(String segment) { this.segment = segment; }
    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }

    @Override public String toString() { return name + " (" + id + ", " + segment + ")"; }
}