package com.avyukti.drools.model;

import java.util.List;

public class Claim {
    private String id;
    private String employee;
    private List<String> tags;
    private List<ExpenseItem> items;

    public Claim(String id, String employee, List<String> tags, List<ExpenseItem> items) {
        this.id = id;
        this.employee = employee;
        this.tags = tags;
        this.items = items;
    }

    public String getId() { return id; }
    public String getEmployee() { return employee; }
    public List<String> getTags() { return tags; }
    public List<ExpenseItem> getItems() { return items; }
}