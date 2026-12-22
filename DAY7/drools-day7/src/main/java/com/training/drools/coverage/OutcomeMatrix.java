package com.training.drools.coverage;

import com.training.drools.engine.RulesEngine;
import com.training.drools.model.LoanApplication;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class OutcomeMatrix {

    public static final int[] CREDIT = {450, 520, 600, 660, 720};
    public static final long[] INCOME = {25000, 35000, 45000, 90000};

    static String key(int credit, long income) { return credit + "|" + income; }

    public static Map<String, String> compute(RulesEngine engine) {
        Map<String, String> m = new LinkedHashMap<>();
        int id = 1;
        for (int cs : CREDIT) {
            for (long inc : INCOME) {
                LoanApplication a = new LoanApplication(id++, 30, inc, cs, 60000, true);
                engine.decide(List.of(a));
                m.put(key(cs, inc), a.getDecision());
            }
        }
        return m;
    }

    public static Map<String, String> loadExpected(Path csv) {
        Map<String, String> m = new LinkedHashMap<>();
        try (var lines = Files.lines(csv)) {
            lines.skip(1).filter(l -> !l.isBlank()).forEach(l -> {
                String[] c = l.split(",");
                m.put(key(Integer.parseInt(c[0]), Long.parseLong(c[1])), c[2]);
            });
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return m;
    }

    public static List<String> mismatches(Map<String, String> actual, Map<String, String> expected) {
        List<String> bad = new ArrayList<>();
        expected.forEach((k, exp) -> {
            if (!exp.equals(actual.get(k))) bad.add(k + " expected " + exp + " but was " + actual.get(k));
        });
        return bad;
    }

    public static void print(Map<String, String> actual, Map<String, String> expected) {
        System.out.println("=== DECISION OUTCOME MATRIX (age 30, amount 60000, employed) ===");
        System.out.printf("%-12s", "credit\\income");
        for (long inc : INCOME) System.out.printf("%-14d", inc);
        System.out.println();
        for (int cs : CREDIT) {
            System.out.printf("%-12d", cs);
            for (long inc : INCOME) {
                String a = actual.get(key(cs, inc));
                boolean ok = a.equals(expected.get(key(cs, inc)));
                System.out.printf("%-14s", ok ? a : a + " (!)");
            }
            System.out.println();
        }
        var bad = mismatches(actual, expected);
        System.out.println(bad.isEmpty() ? "All cells match business expectations."
                                         : "MISMATCHES: " + bad);
    }

    /** args: rulesDrl businessMatrixCsv */
    public static void main(String[] args) {
        print(compute(new RulesEngine(args[0])), loadExpected(Path.of(args[1])));
    }

    private OutcomeMatrix() {}
}