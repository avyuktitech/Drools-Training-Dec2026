package com.training.drools.coverage;

import com.training.drools.engine.RulesEngine;
import com.training.drools.regression.GoldenDataset;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

class RuleCoverageTest {

    static final String RULES = System.getProperty("rules.file", "rules/loan-v1.drl");
    static final double MIN   = Double.parseDouble(System.getProperty("coverage.min", "100"));

    @Test
    void goldenDatasetExercisesEveryRule() {
        RulesEngine engine = new RulesEngine(RULES);
        var coverage = new RuleCoverageListener();
        var apps = GoldenDataset.load(Path.of("data/golden/loan-golden.csv")).stream()
                .map(GoldenDataset.Golden::toApplication).toList();
        engine.decide(apps, coverage);

        System.out.println(coverage.report(engine.kieBase()));
        assertTrue(coverage.percent(engine.kieBase()) >= MIN,
                "Rules never fired by the golden data: " + coverage.uncovered(engine.kieBase()));
    }
}