package com.avyukti.drools.model;

import java.util.List;

public class Order {
    private String id;
    private List<OrderLine> lines;

    public Order(String id, List<OrderLine> lines) {
        this.id = id;
        this.lines = lines;
    }

    public String getId() { return id; }
    public List<OrderLine> getLines() { return lines; }

    // used by the "Repeated item" rule
    public List<String> getDistinctSkus() {
        return lines.stream().map(OrderLine::getSku).distinct().toList();
    }
}