package com.training.drools.perf;

import java.util.ArrayList;
import java.util.List;
import java.util.Random; /** Randomized data for performance testing. */

public final class PerfData {
    public static final int CUSTOMERS = 1_000;
    private static final String[] COUNTRIES = {"IN", "US", "UK", "DE", "SG"};
    private static final String[] TYPES = {"WIRE", "CARD", "UPI", "CASH"};

    public static List<Customer> customers() {
        Random r = new Random(7);
        List<Customer> list = new ArrayList<>();
        for (int i = 1; i <= CUSTOMERS; i++) {
            list.add(new Customer(i, COUNTRIES[r.nextInt(COUNTRIES.length)], r.nextInt(10) > 0));
        }
        return list;
    }

    /** Always returns fresh objects (rules mutate flags). Same seed = same data. */
    public static List<Txn> txns(int n) {
        Random r = new Random(42);
        List<Txn> list = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            list.add(new Txn(i, 1 + r.nextInt(CUSTOMERS), r.nextInt(10_000),
                    TYPES[r.nextInt(TYPES.length)], COUNTRIES[r.nextInt(COUNTRIES.length)]));
        }
        return list;
    }

    private PerfData() {}
}
