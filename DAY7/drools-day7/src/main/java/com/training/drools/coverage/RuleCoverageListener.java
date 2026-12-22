package com.training.drools.coverage;

import org.kie.api.KieBase;
import org.kie.api.definition.KiePackage;
import org.kie.api.definition.rule.Rule;
import org.kie.api.event.rule.AfterMatchFiredEvent;
import org.kie.api.event.rule.DefaultAgendaEventListener;

import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

public class RuleCoverageListener extends DefaultAgendaEventListener {

    private final Map<String, Integer> fired = new TreeMap<>();

    @Override
    public void afterMatchFired(AfterMatchFiredEvent event) {
        fired.merge(event.getMatch().getRule().getName(), 1, Integer::sum);
    }

    public Set<String> allRules(KieBase kb) {
        Set<String> names = new TreeSet<>();
        for (KiePackage p : kb.getKiePackages()) {
            for (Rule r : p.getRules()) names.add(r.getName());
        }
        return names;
    }

    public Set<String> uncovered(KieBase kb) {
        Set<String> u = allRules(kb);
        u.removeAll(fired.keySet());
        return u;
    }

    public double percent(KieBase kb) {
        Set<String> all = allRules(kb);
        return all.isEmpty() ? 100.0 : 100.0 * (all.size() - uncovered(kb).size()) / all.size();
    }

    public String report(KieBase kb) {
        StringBuilder sb = new StringBuilder("=== RULE COVERAGE REPORT ===\n");
        for (String rule : allRules(kb)) {
            int n = fired.getOrDefault(rule, 0);
            sb.append(String.format("  %-40s fired %3d  %s%n", rule, n, n > 0 ? "COVERED" : "** NOT COVERED **"));
        }
        sb.append(String.format("Coverage: %.1f%% (%d of %d rules)%n",
                percent(kb), allRules(kb).size() - uncovered(kb).size(), allRules(kb).size()));
        return sb.toString();
    }
}