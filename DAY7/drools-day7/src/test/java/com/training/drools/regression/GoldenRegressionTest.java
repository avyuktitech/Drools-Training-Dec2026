package com.training.drools.regression;

import com.training.drools.engine.RulesEngine;
import com.training.drools.model.LoanApplication;
import org.junit.jupiter.api.DynamicTest;
import org.junit.jupiter.api.TestFactory;

import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

class GoldenRegressionTest {

    static final String RULES  = System.getProperty("rules.file", "rules/loan-v1.drl");
    static final String GOLDEN = System.getProperty("golden.file", "data/golden/loan-golden.csv");

    @TestFactory
    Stream<DynamicTest> goldenRows() {
        RulesEngine engine = new RulesEngine(RULES);
        return GoldenDataset.load(Path.of(GOLDEN)).stream().map(g ->
            dynamicTest("golden row " + g.id() + " -> " + g.decision(), () -> {
                LoanApplication a = g.toApplication();
                engine.decide(List.of(a));
                assertAll("row " + g.id() + " using " + RULES,
                    () -> assertEquals(g.decision(), a.getDecision(), "decision"),
                    () -> assertEquals(g.reason(), a.getReason() == null ? "" : a.getReason(), "reason"),
                    () -> assertEquals(g.rate(), a.getRate(), 0.0001, "rate"));
            }));
    }
}