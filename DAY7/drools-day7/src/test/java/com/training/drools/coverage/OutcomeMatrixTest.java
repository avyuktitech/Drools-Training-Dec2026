package com.training.drools.coverage;

import com.training.drools.engine.RulesEngine;
import org.junit.jupiter.api.Test;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertTrue;

class OutcomeMatrixTest {

    static final String RULES = System.getProperty("rules.file", "rules/loan-v1.drl");

    @Test
    void outcomesMatchBusinessExpectations() {
        var actual = OutcomeMatrix.compute(new RulesEngine(RULES));
        var expected = OutcomeMatrix.loadExpected(Path.of("data/business/business-matrix.csv"));
        OutcomeMatrix.print(actual, expected);
        var bad = OutcomeMatrix.mismatches(actual, expected);
        assertTrue(bad.isEmpty(), "Outcome mismatches: " + bad);
    }
}