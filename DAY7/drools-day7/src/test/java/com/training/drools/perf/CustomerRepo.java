package com.training.drools.perf;

import java.util.List;

public class CustomerRepo {
    private final List<Customer> customers;
    public CustomerRepo(List<Customer> customers) { this.customers = customers; }
    public List<Customer> findAll() { return customers; }
}