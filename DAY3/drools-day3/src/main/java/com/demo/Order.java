package com.demo;
 
public class Order {
    private String customerName;
    private String segment;
    private double amount;
    private int discount;
    private double total;
    private String tag;
 
    public Order(String customerName, String segment, double amount) {
        this.customerName = customerName; this.segment = segment;
        this.amount = amount; this.total = amount;
    }
    public String getCustomerName() { return customerName; }
    public String getSegment() { return segment; }
    public double getAmount() { return amount; }
    public int getDiscount() { return discount; }
    public void setDiscount(int discount) { this.discount = discount; }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    public String getTag() { return tag; }
    public void setTag(String tag) { this.tag = tag; }
 
    @Override public String toString() {
        return "Order(" + customerName + " amount=" + amount + " discount=" + discount + "% total=" + total + " tag=" + tag + ")";
    }
}
