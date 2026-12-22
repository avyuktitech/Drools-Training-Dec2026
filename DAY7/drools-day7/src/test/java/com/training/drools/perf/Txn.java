package com.training.drools.perf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Txn {
    private final int id;
    private final int customerId;
    private final double amount;
    private final String type;
    private final String country;
    private final List<String> flags = new ArrayList<>();

    public Txn(int id, int customerId, double amount, String type, String country) {
        this.id = id; this.customerId = customerId; this.amount = amount;
        this.type = type; this.country = country;
    }
    public int getId() { return id; }
    public int getCustomerId() { return customerId; }
    public double getAmount() { return amount; }
    public String getType() { return type; }
    public String getCountry() { return country; }

    public void flag(String f) { flags.add(f); }

    /** Order-independent outcome used to prove two rulesets behave identically. */
    public String flagKey() {
        List<String> copy = new ArrayList<>(flags);
        Collections.sort(copy);
        return String.join(",", copy);
    }
}