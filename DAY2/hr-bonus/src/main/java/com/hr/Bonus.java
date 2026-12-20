package com.hr;

import java.util.ArrayList;
import java.util.List;

public class Bonus {
    private String empId;
    private String status = "NEW";    // NEW, ELIGIBLE, NOT_ELIGIBLE
    private int pct;
    private double amount;
    private String approval;          // AUTO, HR_APPROVAL
    private List<String> notes = new ArrayList<>();

    public Bonus(String empId) { this.empId = empId; }

    public String getEmpId() { return empId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public int getPct() { return pct; }
    public void setPct(int pct) { this.pct = pct; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getApproval() { return approval; }
    public void setApproval(String approval) { this.approval = approval; }
    public List<String> getNotes() { return notes; }

    // used when an employee's data changes and the bonus must be recalculated
    public void reset() { pct = 0; amount = 0; approval = null; notes.clear(); }

    @Override public String toString() {
        return empId + " " + status + " " + pct + "% amount=" + amount + " " + approval + " " + notes;
    }
}