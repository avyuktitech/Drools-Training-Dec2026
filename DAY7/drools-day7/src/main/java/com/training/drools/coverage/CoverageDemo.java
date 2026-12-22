package com.training.drools.coverage;

import com.training.drools.engine.RulesEngine;
import com.training.drools.model.LoanApplication;
import com.training.drools.regression.GoldenDataset;

import java.nio.file.Path;
import java.util.List;

public final class CoverageDemo {

    /** args: rulesDrl goldenCsv */
    public static void main(String[] args) {
        RulesEngine engine = new RulesEngine(args[0]);
        RuleCoverageListener coverage = new RuleCoverageListener();
        List<LoanApplication> apps = GoldenDataset.load(Path.of(args[1])).stream()
                .map(GoldenDataset.Golden::toApplication).toList();
        engine.decide(apps, coverage);
        System.out.println(coverage.report(engine.kieBase()));
    }

    private CoverageDemo() {}
}