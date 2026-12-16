package com.demo;
 
import java.util.*;
import org.kie.api.KieServices;
import org.kie.api.event.rule.*;
import org.kie.api.logger.KieRuntimeLogger;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.kie.api.runtime.rule.*;
 
public class Main {
 
    static final KieContainer kc = KieServices.Factory.get().getKieClasspathContainer();
 
    public static void main(String[] args) {
        Map<String, Runnable> demos = new LinkedHashMap<>();
        demos.put("d13", Main::d13);  // chained rules
        demos.put("d14", Main::d14);   // joins across Customer and Account
        demos.put("d15", Main::d15);   // insertLogical and truth maintenance
        demos.put("d16", Main::d16);   // stopping infinite loops
        demos.put("d17", Main::d17);   // tracing firing order
        demos.put("d18", Main::d18);   // loan pricing & Discount workflow
 
        if (args.length == 0) demos.values().forEach(Runnable::run);
        else demos.get(args[0].toLowerCase()).run();
        System.exit(0);   // stop Drools background threads
    }
 
    // ---------------- helpers ----------------
 
    // session that prints every rule as it fires
    static KieSession session(String name) {
        KieSession s = kc.newKieSession(name);
        s.addEventListener(new DefaultAgendaEventListener() {
            @Override public void afterMatchFired(AfterMatchFiredEvent e) {
                System.out.println("  FIRED: " + e.getMatch().getRule().getName());
            }
        });
        return s;
    }
 
    // prints every insert, update and delete in working memory
    static void logWorkingMemory(KieSession s) {
        s.addEventListener(new RuleRuntimeEventListener() {
            public void objectInserted(ObjectInsertedEvent e) { System.out.println("    [wm] + " + e.getObject()); }
            public void objectUpdated(ObjectUpdatedEvent e)   { System.out.println("    [wm] ~ " + e.getObject()); }
            public void objectDeleted(ObjectDeletedEvent e)   { System.out.println("    [wm] - " + e.getOldObject()); }
        });
    }
 
    static void title(String t) { System.out.println("\n==================== " + t + " ===================="); }
    static void step(String t)  { System.out.println("\n--- " + t); }
    static void report(int fired) { System.out.println("  rules fired: " + fired); }
 
    // ---------------- D13: chained rules ----------------
    static void d13() {
        title("D13 Chained rules");
        KieSession s = session("chainSession");
        logWorkingMemory(s);
 
        step("1. insert 3 customers, ONE fireAllRules()");
        s.insert(new Customer("Asha", 32, 150000, 780));
        Customer ravi = new Customer("Ravi", 41, 70000, 720);
        FactHandle hRavi = s.insert(ravi);
        s.insert(new Customer("Kiran", 25, 30000, 800));
        report(s.fireAllRules());
        for (QueryResultsRow row : s.getQueryResults("allOffers")) {
            System.out.println("  offer in memory: " + row.get("$o"));
        }
 
        step("2. Ravi gets a raise: income 70000 -> 120000");
        ravi.setIncome(120000);
        s.update(hRavi, ravi, "income");     // tell the engine which property changed
        report(s.fireAllRules());
        System.out.println("  income bands for Ravi: " + s.getQueryResults("bandsFor", "Ravi").size());
        for (QueryResultsRow row : s.getQueryResults("bandsFor", "Ravi")) {
            System.out.println("    " + row.get("$b"));
        }
        s.dispose();
    }
 
    // ---------------- D14: joins across Customer and Account ----------------
    static void d14() {
        title("D14 Joins across Customer and Account");
        KieSession s = session("joinSession");
 
        step("1. insert 4 customers and 6 accounts");
        for (String n : List.of("Asha", "Ravi", "Meena", "John")) {
            s.insert(new Customer(n, 30, 60000, 720));
        }
        s.insert(new Account("A1", "Asha",  "SAVINGS", 900000));
        s.insert(new Account("A2", "Asha",  "FD",      400000));
        s.insert(new Account("A3", "Asha",  "LOAN",    300000));
        s.insert(new Account("A4", "Ravi",  "SAVINGS",   3000));
        s.insert(new Account("A5", "Ravi",  "CURRENT", 250000));
        s.insert(new Account("A6", "Meena", "SAVINGS", 150000));
        report(s.fireAllRules());
 
        step("2. John opens a savings account with 2,000");
        s.insert(new Account("A7", "John", "SAVINGS", 2000));
        report(s.fireAllRules());
        s.dispose();
    }
 
    // ---------------- D15: insertLogical ----------------
    static void d15() {
        title("D15 insertLogical and truth maintenance");
        KieSession s = session("tmsSession");
        logWorkingMemory(s);
 
        Customer asha = new Customer("Asha", 32, 250000, 780);
        FactHandle h = s.insert(asha);
 
        step("1. Asha score 780");
        report(s.fireAllRules());
        System.out.println("  gold badges: " + s.getQueryResults("goldBadges").size());
 
        step("2. Asha score drops to 700");
        asha.setScore(700);
        s.update(h, asha);
        report(s.fireAllRules());
        System.out.println("  gold badges: " + s.getQueryResults("goldBadges").size());
 
        step("3. Asha score back to 790");
        asha.setScore(790);
        s.update(h, asha);
        report(s.fireAllRules());
        System.out.println("  gold badges: " + s.getQueryResults("goldBadges").size());
        s.dispose();
    }
 
    // ---------------- D16: stopping infinite loops ----------------
    static void d16() {
        title("D16 Stopping infinite loops");
        run16("A-update",   new Order("Asha", "GOLD", 60000));
        run16("A-modify",   new Order("Asha", "GOLD", 60000));
        run16("B-loop",     new Account("A1", "Asha", "SAVINGS", 100000));
        run16("B-noloop",   new Account("A1", "Asha", "SAVINGS", 100000));
        run16("C-pingpong", new Order("Asha", "GOLD", 12345));
        run16("C-lock",     new Order("Asha", "GOLD", 12345));
        run16("D-guards",   new Order("Asha", "GOLD", 12345));
    }
 
    static void run16(String group, Object fact) {
        step(group);
        KieSession s = session("loopSession");
        s.insert(fact);
        s.getAgenda().getAgendaGroup(group).setFocus();   // focus AFTER insert (matters for lock-on-active)
        int n = s.fireAllRules(20);                        // safety limit
        System.out.println("  rules fired: " + n + (n == 20 ? "   <-- hit the limit: INFINITE LOOP" : ""));
        System.out.println("  result: " + fact);
        s.dispose();
    }
 
    // ---------------- D17: tracing firing order ----------------
    static void d17() {
        title("D17 Tracing the exact firing order");
        KieSession s = kc.newKieSession("orderSession");
        ExecutionTracer tracer = new ExecutionTracer();
        s.addEventListener(tracer);
 
        s.insert(new Customer("Asha", 32, 90000, 780));
        s.insert(new Customer("Ravi", 41, 40000, 720));
 
        // optional audit file: target/d17-audit.log
        KieRuntimeLogger logger = KieServices.Factory.get().getLoggers().newFileLogger(s, "target/d17-audit");
        report(s.fireAllRules());
        logger.close();
 
        System.out.println("\n  Firing sequence (assert on this in a unit test):");
        List<String> seq = tracer.getFired();
        for (int i = 0; i < seq.size(); i++) {
            System.out.println("   " + (i + 1) + ". " + seq.get(i));
        }
        s.dispose();
    }
 
    // ---------------- D18: loan pricing workflow ----------------
    static void d18() {
        title("D18 Loan pricing and discount workflow");
        KieSession s = session("pricingSession");
 
        Customer asha = new Customer("Asha", 32, 150000, 780);
        asha.setSegment("GOLD");
        s.insert(asha);
        s.insert(new Customer("Ravi",  41,  70000, 720));
        s.insert(new Customer("John",  35,  45000, 680));
        s.insert(new Customer("Meena", 29,  40000, 600));
        s.insert(new Customer("Dev",   27,  80000, 760));
 
        s.insert(new Account("A1", "Asha",  "SAVINGS", 500000));
        s.insert(new Account("A2", "Asha",  "FD",      300000));
        s.insert(new Account("A3", "Ravi",  "SAVINGS", 600000));
        s.insert(new Account("A4", "Meena", "SAVINGS", 100000));
 
        List<LoanApplication> loans = List.of(
            new LoanApplication("L1", "Asha",  1000000, 120),
            new LoanApplication("L2", "Ravi",   500000, 300),
            new LoanApplication("L3", "John",   300000,  60),
            new LoanApplication("L4", "Meena",  200000,  36),
            new LoanApplication("L5", "Dev",    400000,   6));
        loans.forEach(s::insert);
 
        // focus stack: push in reverse so validation runs first
        for (String g : List.of("final", "discount", "pricing", "validation")) {
            s.getAgenda().getAgendaGroup(g).setFocus();
        }
        report(s.fireAllRules());
 
        System.out.printf("%n%-4s %-6s %-9s %6s %6s %6s %6s %10s  %s%n",
                "Loan", "Name", "Status", "Base", "Prem", "Disc", "Final", "EMI", "Notes");
        for (LoanApplication l : loans) {
            System.out.printf("%-4s %-6s %-9s %6.2f %6.2f %6.2f %6.2f %10.0f  %s%n",
                    l.getId(), l.getApplicantName(), l.getStatus(), l.getBaseRate(), l.getPremium(),
                    l.getDiscount(), l.getFinalRate(), l.getEmi(), l.getNotes());
        }
        s.dispose();
    }
}
