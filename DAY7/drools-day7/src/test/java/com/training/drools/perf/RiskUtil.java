package com.training.drools.perf;

public final class RiskUtil {
    private static final int ITERATIONS = 20_000;

    /** Deterministic but deliberately CPU-heavy; returns 0..99 based on the amount. */
    public static double score(double amount) {
        double acc = 0;
        for (int i = 1; i <= ITERATIONS; i++) acc += Math.sqrt(i + amount);
        return (amount % 100) + (acc < 0 ? 1 : 0);
    }

    private RiskUtil() {}
}