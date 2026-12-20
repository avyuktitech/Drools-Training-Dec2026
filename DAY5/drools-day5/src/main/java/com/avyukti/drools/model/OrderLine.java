package com.avyukti.drools.model;

public class OrderLine {
    private String sku;
    private int quantity;
    private double unitPrice;

    public OrderLine(String sku, int quantity, double unitPrice) {
        this.sku = sku;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getSku() { return sku; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }
}