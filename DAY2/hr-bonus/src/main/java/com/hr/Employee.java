package com.hr;

public class Employee {
    private String id;
    private String name;
    private String dept;      // SALES, IT, HR ...
    private int years;        // years of service
    private int rating;       // 1 to 5
    private double salary;    // annual, INR
    private String status;    // ACTIVE, NOTICE

    public Employee(String id, String name, String dept, int years, int rating, double salary, String status) {
        this.id = id; this.name = name; this.dept = dept; this.years = years;
        this.rating = rating; this.salary = salary; this.status = status;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getDept() { return dept; }
    public int getYears() { return years; }
    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
    public double getSalary() { return salary; }
    public String getStatus() { return status; }
}