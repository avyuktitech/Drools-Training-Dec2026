package com.training.bank;

import com.training.bank.model.*;

import java.util.Comparator;
import java.util.List;

/**
 * Mini bank demo. Run everything, or one section:
 *   mvn -q compile exec:java                         (all sections)
 *   mvn -q compile exec:java "-Dexec.args=loans"     (loans | transactions | fraud | offers)
 */
public class BankDemo {

    public static void main(String[] args) {
        String section = args.length > 0 ? args[0].toLowerCase() : "all";
        boolean all = section.equals("all");

        if (all || section.equals("loans"))        loans();
        if (all || section.equals("transactions")) transactions();
        if (all || section.equals("fraud"))        fraud();
        if (all || section.equals("offers"))       offers();
    }

    // ------------------------------------------------------------------ 1
    static void loans() {
        heading("1. LOAN ELIGIBILITY AND PRICING (loan.drl)");
        List<LoanApplication> apps = List.of(
            //                  name      age  kyc   income   credit  amount     tenure  existing EMI
            new LoanApplication("Ravi",    35, true,   80000, 790,   500000,  60,     0),
            new LoanApplication("Sana",    19, true,   30000, 700,   100000,  24,     0),
            new LoanApplication("Kiran",   40, false,  90000, 760,   300000,  36,     0),
            new LoanApplication("Mohan",   45, true,   60000, 610,   200000,  36,     0),
            new LoanApplication("Priya",   38, true,   50000, 720,  1200000,  48, 15000),
            new LoanApplication("Vikram",  50, true,  300000, 810,  3000000,  60, 20000),
            new LoanApplication("Neha",    29, true,   70000, 705,   400000,  48,  5000));

        BankEngine.evaluateLoans(apps);
        System.out.printf("  %-8s %-9s %5s  %s%n", "Name", "Status", "Rate", "Reason");
        apps.forEach(a -> System.out.println("  " + a));
    }

    // ------------------------------------------------------------------ 2
    static void transactions() {
        heading("2. TRANSACTION VALIDATION AND POSTING (transaction.drl)");
        Customer asha = new Customer("C1", "Asha", 30, "IN", true, 120000, 780);
        Customer ben  = new Customer("C2", "Ben",  34, "IN", false, 60000, 650);
        Account a1 = new Account("A-1001", "C1", "SAVINGS", "IN", 200000);
        Account a2 = new Account("A-1002", "C2", "CURRENT", "IN",  80000);
        Account a3 = new Account("A-1003", "C1", "CURRENT", "IN",  50000);
        a3.setStatus("FROZEN");

        List<Transaction> txns = List.of(
            new Transaction("TX1", "A-1001", "WITHDRAW",  30000, "IN", 11),  // approved
            new Transaction("TX2", "A-1001", "WITHDRAW",  75000, "IN", 12),  // daily limit
            new Transaction("TX3", "A-1001", "DEPOSIT",   25000, "IN", 13),  // approved
            new Transaction("TX4", "A-1002", "WITHDRAW",  90000, "IN", 14),  // insufficient funds
            new Transaction("TX5", "A-1002", "WITHDRAW",  60000, "IN", 15),  // KYC required
            new Transaction("TX6", "A-1002", "WITHDRAW",  20000, "IN", 16),  // approved
            new Transaction("TX7", "A-1003", "WITHDRAW",   1000, "IN", 17),  // frozen
            new Transaction("TX8", "A-1001", "WITHDRAW", 194500, "IN", 18)); // savings minimum balance

        try (BankEngine.TransactionProcessor p =
                 new BankEngine.TransactionProcessor(List.of(asha, ben), List.of(a1, a2, a3))) {
            txns.forEach(t -> System.out.println("  " + p.process(t)));
        }
        System.out.println("\n  Final account state:");
        List.of(a1, a2, a3).forEach(a -> System.out.println("  " + a));
    }

    // ------------------------------------------------------------------ 3
    static void fraud() {
        heading("3. FRAUD AND AML MONITORING (fraud.drl)");
        List<Account> accounts = List.of(
            new Account("A-1001", "C1", "SAVINGS", "IN", 500000),
            new Account("A-1002", "C2", "CURRENT", "IN", 500000),
            new Account("A-1003", "C3", "CURRENT", "IN", 500000));
        List<Transaction> txns = List.of(
            new Transaction("F1", "A-1001", "WITHDRAW",   5000, "IN", 11),
            new Transaction("F2", "A-1001", "WITHDRAW",   3000, "IN", 15),
            new Transaction("F3", "A-1002", "WITHDRAW", 120000, "IN", 14),
            new Transaction("F4", "A-1002", "WITHDRAW",   5000, "NG", 16),
            new Transaction("F5", "A-1003", "WITHDRAW",  48000, "IN",  2),
            new Transaction("F6", "A-1003", "WITHDRAW",  47000, "IN",  3),
            new Transaction("F7", "A-1003", "WITHDRAW",  46000, "IN",  3));

        List<Alert> alerts = BankEngine.scanForFraud(accounts, txns);
        alerts.sort(Comparator.comparing(Alert::getAccountNo).thenComparing(Alert::getSeverity));
        System.out.println("  Alerts raised: " + alerts.size());
        alerts.forEach(a -> System.out.println("  " + a));
        System.out.println("\n  Account status after scan:");
        accounts.forEach(a -> System.out.println("  " + a.getAccountNo() + " -> " + a.getStatus()));
    }

    // ------------------------------------------------------------------ 4
    static void offers() {
        heading("4. SEGMENTATION AND OFFERS (offers.drl)");
        List<Customer> customers = List.of(
            new Customer("C1", "Asha", 30, "IN", true,  120000, 780),
            new Customer("C2", "Ben",  22, "IN", false,  20000, 640),
            new Customer("C3", "Chen", 45, "IN", true,  250000, 810),
            new Customer("C4", "Dev",  52, "IN", true,   90000, 700));
        List<Account> accounts = List.of(
            new Account("A-1", "C1", "SAVINGS", "IN", 1500000),
            new Account("A-2", "C1", "CURRENT", "IN",  200000),
            new Account("A-3", "C2", "SAVINGS", "IN",   40000),
            new Account("A-4", "C3", "SAVINGS", "IN", 6500000),
            new Account("A-5", "C4", "SAVINGS", "IN",  300000));

        List<Offer> offers = BankEngine.segmentAndOffer(customers, accounts);
        System.out.println("  Segments:");
        customers.forEach(c -> System.out.printf("  %-5s %s%n", c.getName(), c.getSegment()));
        System.out.println("\n  Offers:");
        offers.sort(Comparator.comparing(Offer::getCustomerId).thenComparing(Offer::getCode));
        offers.forEach(o -> System.out.println("  " + o));
    }

    private static void heading(String text) {
        System.out.println();
        System.out.println("=".repeat(72));
        System.out.println("  " + text);
        System.out.println("=".repeat(72));
    }
}