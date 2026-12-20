package com.avyukti.drools;

import com.avyukti.drools.model.Claim;
import com.avyukti.drools.model.ExpenseItem;
import java.util.List;

/** Same four claims for D29 and D30. */
public class ExpenseData {

    public static List<Claim> claims() {
        return List.of(
            new Claim("CL-1", "Asha", List.of("URGENT"), List.of(
                new ExpenseItem("CL-1", "TRAVEL", 1200, true),
                new ExpenseItem("CL-1", "TRAVEL", 800, true),
                new ExpenseItem("CL-1", "TRAVEL", 1000, true),
                new ExpenseItem("CL-1", "MEALS", 600, true))),
            new Claim("CL-2", "Ravi", List.of(), List.of(
                new ExpenseItem("CL-2", "HOTEL", 18000, true),
                new ExpenseItem("CL-2", "FLIGHT", 14000, true))),
            new Claim("CL-3", "Meena", List.of("CLIENT"), List.of(
                new ExpenseItem("CL-3", "GIFT", 3000, false),
                new ExpenseItem("CL-3", "MEALS", 900, false))),
            new Claim("CL-4", "John", List.of(), List.of()));
    }
}