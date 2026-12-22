package com.training.drools.perf;

import com.training.drools.engine.RulesEngine;
import org.kie.api.KieBase;
import org.kie.api.runtime.KieSession;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public final class PerfBenchmark {

    public record Result(String rules, long buildMs, double avgRunMs, int fired,
                         Map<Integer, String> outcome) {}

    private static final int WARMUP = 1, RUNS = 3; // warmup run to avoid JIT overhead, then average of RUNS runs

    public static Result run(String drl, int facts) {
        long b0 = System.nanoTime();
        KieBase kb = RulesEngine.build(drl);
        long buildMs = (System.nanoTime() - b0) / 1_000_000;

        long totalNs = 0;
        int fired = 0;
        Map<Integer, String> outcome = new TreeMap<>(); // TreeMap to ensure deterministic ordering of keys for comparison

        for (int i = 0; i < WARMUP + RUNS; i++) {
            List<Customer> customers = PerfData.customers();
            List<Txn> txns = PerfData.txns(facts);
            KieSession s = kb.newKieSession();
            try {
                s.setGlobal("repo", new CustomerRepo(customers));
                long t0 = System.nanoTime();               // insert + fire = real cost
                customers.forEach(s::insert);
                txns.forEach(s::insert);
                fired = s.fireAllRules();
                long ns = System.nanoTime() - t0;
                if (i >= WARMUP) totalNs += ns;
            } finally {
                s.dispose();
            }
            if (i == WARMUP + RUNS - 1) txns.forEach(t -> outcome.put(t.getId(), t.flagKey()));
        }
        return new Result(drl, buildMs, totalNs / (double) RUNS / 1_000_000.0, fired, outcome);
    }

    public static void report(Result slow, Result fast) {
        System.out.println("=== BEFORE / AFTER TIMING ===");
        System.out.printf("%-30s build %5d ms   run %9.1f ms   rules fired %d%n",
                slow.rules(), slow.buildMs(), slow.avgRunMs(), slow.fired());
        System.out.printf("%-30s build %5d ms   run %9.1f ms   rules fired %d%n",
                fast.rules(), fast.buildMs(), fast.avgRunMs(), fast.fired());
        System.out.printf("Speed-up: %.1fx   Same outcomes: %s%n",
                slow.avgRunMs() / fast.avgRunMs(), slow.outcome().equals(fast.outcome()));
    }

    /** args: [slowDrl] [fastDrl] [facts] */
    public static void main(String[] args) {
        String slow = args.length > 0 ? args[0] : "rules/perf-slow.drl";
        String fast = args.length > 1 ? args[1] : "rules/perf-optimised.drl";
        int facts   = args.length > 2 ? Integer.parseInt(args[2]) : 10_000;
        report(run(slow, facts), run(fast, facts));
    }

    private PerfBenchmark() {}
}