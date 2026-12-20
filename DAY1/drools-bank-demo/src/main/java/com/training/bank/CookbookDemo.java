package com.training.bank;

import com.training.bank.model.Customer;

import java.util.List;

/**
 * Runs the rules in training/cookbook.drl against four customers.
 *   mvn -q compile exec:java "-Dexec.mainClass=com.training.bank.CookbookDemo"
 */
public class CookbookDemo {
    public static void main(String[] args) {
        List<Customer> customers = List.of(
            new Customer("C1", "Asha", 30, "IN", true,  120000, 780).withTags("VIP"),
            new Customer("C2", "Ben",  16, "FR", false,      0, 560),
            new Customer("C3", "Arun", 65, "UK", true,   20000, 640),
            new Customer("C4", "Chen", 45, "US", true,   60000, 710));

        System.out.println("Facts inserted:");
        customers.forEach(c -> System.out.printf("  %-5s age=%d country=%s income=%.0f credit=%d kyc=%b%n",
                c.getName(), c.getAge(), c.getCountry(), c.getMonthlyIncome(), c.getCreditScore(), c.isKycVerified()));
        System.out.println("\nRules:");
        BankEngine.runCookbook(customers);
    }
}