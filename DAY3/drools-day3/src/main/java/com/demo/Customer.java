package com.demo;
 
public class Customer {
    private String name;
    private int age;
    private int income;          // monthly, INR
    private int score;           // credit score
    private String segment = "REGULAR";
 
    public Customer(String name, int age, int income, int score) {
        this.name = name; this.age = age; this.income = income; this.score = score;
    }
    public String getName() { return name; }
    public int getAge() { return age; }
    public int getIncome() { return income; }
    public void setIncome(int income) { this.income = income; }
    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public String getSegment() { return segment; }
    public void setSegment(String segment) { this.segment = segment; }
 
    @Override public String toString() {
        return "Customer(" + name + " score=" + score + " income=" + income + " " + segment + ")";
    }
}
