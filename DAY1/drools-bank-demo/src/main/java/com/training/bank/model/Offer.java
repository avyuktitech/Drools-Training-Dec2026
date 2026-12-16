package com.training.bank.model;

/** Created by offer rules. */
public class Offer {
    private final String customerId;
    private final String code;
    private final String text;

    public Offer(String customerId, String code, String text) {
        this.customerId = customerId;
        this.code = code;
        this.text = text;
    }

    public String getCustomerId() { return customerId; }
    public String getCode() { return code; }
    public String getText() { return text; }

    @Override public String toString() { return customerId + " -> " + code + ": " + text; }
}