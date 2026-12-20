package com.demo;
 
public class Order {
    private String id;
    private String customerName;
    private String segment;          // GOLD, SILVER, REGULAR
    private double amount;
    private String channel;          // ONLINE, STORE
    private int discount;            // %
    private String appliedRule;      // which rule priced it
    private double shippingFee = -1; // -1 = not decided yet
 
    public Order(String id, String customerName, String segment, double amount, String channel) {
        this.id = id; this.customerName = customerName; this.segment = segment;
        this.amount = amount; this.channel = channel;
    }
    public String getId() { return id; }
    public String getCustomerName() { return customerName; }
    public String getSegment() { return segment; }
    public double getAmount() { return amount; }
    public String getChannel() { return channel; }
    public int getDiscount() { return discount; }
    public void setDiscount(int discount) { this.discount = discount; }
    public String getAppliedRule() { return appliedRule; }
    public void setAppliedRule(String appliedRule) { this.appliedRule = appliedRule; }
    public double getShippingFee() { return shippingFee; }
    public void setShippingFee(double shippingFee) { this.shippingFee = shippingFee; }
 
    @Override public String toString() {
        return "Order(" + id + " " + customerName + " " + segment + " " + amount + " " + channel
                + " discount=" + discount + "% rule=" + appliedRule + " ship=" + shippingFee + ")";
    }
}
