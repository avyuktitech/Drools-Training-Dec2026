package com.hr;

import java.util.*;
import org.kie.api.KieServices;
import org.kie.api.event.rule.AfterMatchFiredEvent;
import org.kie.api.event.rule.DefaultAgendaEventListener;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.kie.api.runtime.rule.FactHandle;

public class Main {

    public static void main(String[] args) {
        KieContainer kc = KieServices.Factory.get().getKieClasspathContainer();
        KieSession s = kc.newKieSession("bonusSession");
        s.addEventListener(new DefaultAgendaEventListener() {
            @Override public void afterMatchFired(AfterMatchFiredEvent e) {
                System.out.println("  FIRED: " + e.getMatch().getRule().getName());
            }
        });

        List<Employee> emps = List.of(
            new Employee("E1", "Asha",  "SALES", 6, 5, 1800000, "ACTIVE"),
            new Employee("E2", "Ravi",  "IT",    3, 4, 1200000, "ACTIVE"),
            new Employee("E3", "Meena", "HR",    7, 3,  900000, "ACTIVE"),
            new Employee("E4", "John",  "SALES", 2, 1,  800000, "ACTIVE"),
            new Employee("E5", "Kiran", "IT",    4, 4, 1000000, "NOTICE"),
            new Employee("E6", "Dev",   "IT",    0, 5,  700000, "ACTIVE"));

        Map<String, Bonus> bonuses = new LinkedHashMap<>();
        Map<String, FactHandle> empH = new HashMap<>();
        Map<String, FactHandle> bonusH = new HashMap<>();

        // INSERT
        for (Employee e : emps) {
            Bonus b = new Bonus(e.getId());
            bonuses.put(e.getId(), b);
            empH.put(e.getId(), s.insert(e));
            bonusH.put(e.getId(), s.insert(b));
        }

        System.out.println("===== 1. Annual bonus run =====");
        runStages(s, "eligibility", "calculation", "approval");
        print(emps, bonuses);

        // UPDATE: Ravi's rating revised after appeal
        System.out.println("\n===== 2. Ravi rating revised 4 -> 5 (update) =====");
        Employee ravi = emps.get(1);
        Bonus rb = bonuses.get("E2");
        ravi.setRating(5);
        rb.reset();
        s.update(empH.get("E2"), ravi);
        s.update(bonusH.get("E2"), rb);
        runStages(s, "calculation", "approval");
        System.out.println("  Ravi now: " + rb);

        // DELETE: Meena resigned, remove from the bonus cycle
        System.out.println("\n===== 3. Meena resigned (delete) =====");
        s.delete(empH.get("E3"));
        s.delete(bonusH.get("E3"));
        System.out.println("  facts left in session: " + s.getFactCount());

        s.dispose();
    }

    // Agenda focus is a stack: push in reverse so the first stage runs first
    static void runStages(KieSession s, String... stages) {
        for (int i = stages.length - 1; i >= 0; i--) {
            s.getAgenda().getAgendaGroup(stages[i]).setFocus();
        }
        System.out.println("  rules fired: " + s.fireAllRules());
    }

    static void print(List<Employee> emps, Map<String, Bonus> bonuses) {
        System.out.println();
        System.out.printf("%-4s %-6s %-6s %-13s %4s %10s %-12s %s%n",
                "ID", "Name", "Dept", "Status", "Pct", "Amount", "Approval", "Notes");
        for (Employee e : emps) {
            Bonus b = bonuses.get(e.getId());
            System.out.printf("%-4s %-6s %-6s %-13s %3d%% %10.0f %-12s %s%n",
                    e.getId(), e.getName(), e.getDept(), b.getStatus(), b.getPct(),
                    b.getAmount(), b.getApproval() == null ? "-" : b.getApproval(), b.getNotes());
        }
    }
}