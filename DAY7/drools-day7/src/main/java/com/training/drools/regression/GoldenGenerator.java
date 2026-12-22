package com.training.drools.regression;

import com.training.drools.engine.RulesEngine;
import com.training.drools.model.LoanApplication;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class GoldenGenerator {

    /** args: rulesDrl goldenCsv  (overwrites expected columns using the given rules) */
    public static void main(String[] args) throws IOException {
        RulesEngine engine = new RulesEngine(args[0]);
        Path csv = Path.of(args[1]);
        List<String> out = new ArrayList<>();
        out.add("id,age,income,creditScore,amount,employed,expectedDecision,expectedReason,expectedRate");
        for (var g : GoldenDataset.load(csv)) {
            LoanApplication a = g.toApplication();
            engine.decide(List.of(a));
            out.add(String.join(",", String.valueOf(g.id()), String.valueOf(g.age()),
                    String.valueOf((long) g.income()), String.valueOf(g.creditScore()),
                    String.valueOf((long) g.amount()), String.valueOf(g.employed()),
                    a.getDecision(), a.getReason() == null ? "" : a.getReason(),
                    String.valueOf(a.getRate())));
        }
        Files.write(csv, out);
        System.out.println("Golden file regenerated: " + csv);
    }

    private GoldenGenerator() {}
}