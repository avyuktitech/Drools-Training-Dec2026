package com.avyukti.drools.model;

public class TelecomCustomer {
    private String id;
    private String name;
    private String type;          // PREPAID or POSTPAID
    private int years;
    private double dataLimitGb;
    private double dataUsedGb;
    private int overdueDays;
    private String status = "ACTIVE";

    public TelecomCustomer(String id, String name, String type, int years,
                           double dataLimitGb, double dataUsedGb, int overdueDays) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.years = years;
        this.dataLimitGb = dataLimitGb;
        this.dataUsedGb = dataUsedGb;
        this.overdueDays = overdueDays;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getType() { return type; }
    public int getYears() { return years; }
    public double getDataLimitGb() { return dataLimitGb; }
    public double getDataUsedGb() { return dataUsedGb; }
    public int getOverdueDays() { return overdueDays; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}