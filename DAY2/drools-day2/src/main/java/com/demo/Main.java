package com.demo;

import java.util.List;
import org.kie.api.KieServices;
import org.kie.api.event.rule.AfterMatchFiredEvent;
import org.kie.api.event.rule.DefaultAgendaEventListener;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.kie.api.runtime.StatelessKieSession;
import org.kie.api.runtime.rule.FactHandle;

public class Main {

    static KieContainer kc = KieServices.Factory.get().getKieClasspathContainer();

    public static void main(String[] args) {
        d6WorkingMemory();
        d7KieBases();
        d8d9LoanRules();
        d10AgendaGroups();
        d11RuleflowGroups();
        d12ActivationGroup();
    }

    // Prints every rule that fires
    static KieSession session(String name) {
        KieSession s = kc.newKieSession(name);
        s.addEventListener(new DefaultAgendaEventListener() {
            @Override public void afterMatchFired(AfterMatchFiredEvent e) {
                System.out.println("  FIRED: " + e.getMatch().getRule().getName());
            }
        });
        return s;
    }

    static void title(String t) { System.out.println("\n===== " + t + " ====="); }

    // D6: insert, update, delete
    static void d6WorkingMemory() {
        title("D6 insert / update / delete");
        KieSession s = session("basicSession");

        Customer asha = new Customer("Asha", 30, 90000, 780);
        Customer ravi = new Customer("Ravi", 40, 40000, 550);
        s.insert(asha);
        FactHandle hRavi = s.insert(ravi);
        System.out.println("fired = " + s.fireAllRules());

        ravi.setScore(700);                       // changed but engine not told
        System.out.println("without update, fired = " + s.fireAllRules());

        s.update(hRavi, ravi);                    // now engine knows
        System.out.println("after update, fired = " + s.fireAllRules());

        FactHandle hK = s.insert(new Customer("Kiran", 25, 20000, 500));
        System.out.println("insert Kiran, fired = " + s.fireAllRules());

        s.delete(hK);
        System.out.println("delete Kiran, fired = " + s.fireAllRules());
        System.out.println("facts left = " + s.getFactCount());
        s.dispose();
    }

    // D7: multiple KieBases, stateful vs stateless
    static void d7KieBases() {
        title("D7 kmodule.xml");
        for (String kb : kc.getKieBaseNames()) {
            System.out.println(kb + " -> " + kc.getKieSessionNamesInKieBase(kb));
        }
        StatelessKieSession sl = kc.newStatelessKieSession("loanStateless");
        Loan l = new Loan("Meena", 100000);
        sl.execute(List.of(new Customer("Meena", 19, 30000, 720), l));
        System.out.println("stateless result: " + l);
    }

    // D8 + D9: loan eligibility with salience
    static void d8d9LoanRules() {
        title("D8/D9 loan rules + salience");
        KieSession s = session("loanSession");
        Customer asha = new Customer("Asha", 30, 90000, 780);
        asha.setSegment("GOLD");
        Loan l1 = new Loan("Asha", 600000);
        Loan l2 = new Loan("Ravi", 300000);
        Loan l3 = new Loan("John", 200000);
        s.insert(asha);
        s.insert(new Customer("Ravi", 40, 40000, 550));
        s.insert(new Customer("John", 35, 30000, 680));
        s.insert(l1); s.insert(l2); s.insert(l3);
        System.out.println("fired = " + s.fireAllRules());
        System.out.println(l1);
        System.out.println(l2);
        System.out.println(l3);
        s.dispose();
    }

    // D10: agenda groups with setFocus (stack: last pushed runs first)
    static void d10AgendaGroups() {
        title("D10 agenda groups");
        KieSession s = session("flowSession");
        Loan l = new Loan("Asha", 500000);
        s.insert(new Customer("Asha", 30, 90000, 780));
        s.insert(l);

        System.out.println("no focus, fired = " + s.fireAllRules());   // 0

        s.getAgenda().getAgendaGroup("decision").setFocus();
        s.getAgenda().getAgendaGroup("validation").setFocus();         // top of stack
        System.out.println("with focus, fired = " + s.fireAllRules());
        System.out.println(l);
        s.dispose();
    }

    // D11: ruleflow groups run in sequence from code
    static void d11RuleflowGroups() {
        title("D11 ruleflow groups");
        KieSession s = session("flowSession");
        Loan l = new Loan("Asha", 500000);
        s.insert(new Customer("Asha", 30, 90000, 780));
        s.insert(l);

        for (String stage : List.of("rf-validation", "rf-eligibility", "rf-pricing")) {
            s.getAgenda().getAgendaGroup(stage).setFocus();
            s.fireAllRules();
            System.out.println("after " + stage + ": " + l.getStatus());
        }
        System.out.println(l);
        s.dispose();
    }

    // D12: activation group, only the best offer fires
    static void d12ActivationGroup() {
        title("D12 activation group");
        KieSession s = session("flowSession");
        Loan l = new Loan("Asha", 500000);
        s.insert(new Customer("Asha", 30, 90000, 790));   // matches all 3 offers
        s.insert(l);
        s.getAgenda().getAgendaGroup("offers").setFocus();
        System.out.println("fired = " + s.fireAllRules());   // 1
        System.out.println(l);                                // offer=PREMIUM_CARD
        s.dispose();
    }
}