package com.training.bank.model;

/** Created by fraud rules. */
public class Alert {
    private final String severity;        // MEDIUM, HIGH, CRITICAL
    private final String type;
    private final String accountNo;
    private final String message;

    public Alert(String severity, String type, String accountNo, String message) {
        this.severity = severity;
        this.type = type;
        this.accountNo = accountNo;
        this.message = message;
    }

    public String getSeverity() { return severity; }
    public String getType() { return type; }
    public String getAccountNo() { return accountNo; }
    public String getMessage() { return message; }

    @Override public String toString() {
        return String.format("[%-8s] %-13s %s  %s", severity, type, accountNo, message);
    }
}