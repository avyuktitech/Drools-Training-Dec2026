package com.training.drools.model;
public class Message {
    private String type, text;
    public Message(String type, String text) { this.type = type; this.text = text; }
    public String getType() { return type; }
    public String getText() { return text; }
}