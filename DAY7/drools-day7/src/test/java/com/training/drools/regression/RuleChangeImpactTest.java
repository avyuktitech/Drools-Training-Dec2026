package com.training.drools.regression;

import org.junit.jupiter.api.Test;

import java.nio.file.Path;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RuleChangeImpactTest {

    /** Change ticket: "standard loans may go up to 2.5x income" -> only row 15 may change. */
    @Test
    void v2ChangesOnlyTheApprovedRecords() {
        var data = GoldenDataset.load(Path.of("data/golden/loan-golden.csv"));
        var diffs = RegressionComparator.compare("rules/loan-v1.drl", "rules/loan-v2.drl", data);
        Set<Integer> changed = diffs.stream().map(RegressionComparator.Diff::id).collect(Collectors.toSet());
        assertEquals(Set.of(15), changed, "Unapproved outcome changes: " + diffs);
    }
}