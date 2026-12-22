package com.training.drools.perf;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PerfComparisonTest {

    static final String FAST = System.getProperty("perf.rules", "rules/perf-optimised.drl");

    @Test
    void optimisedRulesetGivesSameOutcomesOn10000Facts() {
        var slow = PerfBenchmark.run("rules/perf-slow.drl", 10_000);
        var fast = PerfBenchmark.run(FAST, 10_000);
        PerfBenchmark.report(slow, fast);
        assertEquals(slow.outcome(), fast.outcome(), "Optimised ruleset changed behaviour!");
    }
}