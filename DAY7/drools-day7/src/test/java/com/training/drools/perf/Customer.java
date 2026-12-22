package com.training.drools.perf;

public class Customer {
    private final int id;
    private final String country;
    private final boolean active;

    public Customer(int id, String country, boolean active) {
        this.id = id; this.country = country; this.active = active;
    }
    public int getId() { return id; }
    public String getCountry() { return country; }
    public boolean isActive() { return active; }
}