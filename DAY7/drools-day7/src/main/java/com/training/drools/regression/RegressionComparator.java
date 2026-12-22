package com.training.drools.regression;

import com.training.drools.engine.RulesEngine;
import com.training.drools.model.LoanApplication;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class RegressionComparator {

    public record Diff(int id, String before, String after) {}

    public static List<Diff> compare(String baselineDrl, String candidateDrl,
                                     List<GoldenDataset.Golden> data) {
        RulesEngine before = new RulesEngine(baselineDrl);
        RulesEngine after = new RulesEngine(candidateDrl);
        List<Diff> diffs = new ArrayList<>();
        for (GoldenDataset.Golden g : data) {
            LoanApplication x = g.toApplication();
            LoanApplication y = g.toApplication();
            before.decide(List.of(x));
            after.decide(List.of(y));
            if (!summary(x).equals(summary(y))) {
                diffs.add(new Diff(g.id(), summary(x), summary(y)));
            }
        }
        return diffs;
    }

    static String summary(LoanApplication a) {
        return a.getDecision() + "/" + a.getReason() + "/" + a.getRate();
    }

    /** args: baselineDrl candidateDrl goldenCsv [--fail-on-diff] */
    public static void main(String[] args) {
        var data = GoldenDataset.load(Path.of(args[2]));
        var diffs = compare(args[0], args[1], data);

        System.out.println("=== RULE CHANGE IMPACT REPORT ===");
        System.out.printf("Baseline : %s%nCandidate: %s%n", args[0], args[1]);
        System.out.printf("Records  : %d, changed outcomes: %d%n", data.size(), diffs.size());
        diffs.forEach(d -> System.out.printf("  id=%-3d  %s  ->  %s%n", d.id(), d.before(), d.after()));

        boolean failOnDiff = args.length > 3 && "--fail-on-diff".equals(args[3]);
        if (failOnDiff && !diffs.isEmpty()) System.exit(1);
    }

    private RegressionComparator() {}
}