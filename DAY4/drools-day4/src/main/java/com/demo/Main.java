package com.demo;
 
import java.io.InputStream;
import java.util.*;
import org.drools.decisiontable.InputType;
import org.drools.decisiontable.SpreadsheetCompiler;
import org.kie.api.KieServices;
import org.kie.api.io.ResourceType;
import org.kie.api.event.rule.AfterMatchFiredEvent;
import org.kie.api.event.rule.DefaultAgendaEventListener;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;
import org.kie.api.runtime.rule.*;
import org.kie.internal.utils.KieHelper;
import org.slf4j.LoggerFactory;
 
public class Main {
 
    static final KieContainer kc = KieServices.Factory.get().getKieClasspathContainer();
    static final String XLSX = "/rules/dtable/discount-rules.drl.xlsx";
 
    public static void main(String[] args) throws Exception {
        Map<String, Runnable> demos = new LinkedHashMap<>();
        demos.put("d19", Main::d19);
        demos.put("d20", Main::d20);
        demos.put("d21", Main::d21);
        demos.put("d22", Main::d22);
        demos.put("d23", Main::d23);
        demos.put("d24", Main::d24);
        demos.put("d25", Main::d25);
 
        if (args.length == 0) demos.values().forEach(Runnable::run);
        else demos.getOrDefault(args[0].toLowerCase(),
                () -> System.out.println("Unknown demo. Use one of: " + demos.keySet())).run();
        System.exit(0);   // stop Drools background threads
    }
 
    // ---------------- helpers ----------------
    static KieSession session(String name) {
        return listen(kc.newKieSession(name));
    }
    static KieSession listen(KieSession s) {
        s.addEventListener(new DefaultAgendaEventListener() {
            @Override public void afterMatchFired(AfterMatchFiredEvent e) {
                System.out.println("  FIRED: " + e.getMatch().getRule().getName());
            }
        });
        return s;
    }
    // Builds a session straight from both Excel sheets (bypasses kmodule.xml)
    static KieSession dtableSession() {
        KieHelper helper = new KieHelper();
        helper.addContent(sheetDrl("Discounts"), ResourceType.DRL);
        helper.addContent(shippingDrl(), ResourceType.DRL);
        return listen(helper.build().newKieSession());
    }
    static String sheetDrl(String sheet) {
        try (InputStream in = Main.class.getResourceAsStream(XLSX)) {
            if (in == null) throw new IllegalStateException("Not found on classpath: " + XLSX);
            return new SpreadsheetCompiler().compile(in, sheet);
        } catch (java.io.IOException e) {
            throw new java.io.UncheckedIOException(e);
        }
    }
    // The Shipping sheet has no Import or Sequential rows, so add them here
    static String shippingDrl() {
        String drl = sheetDrl("Shipping")
                .replaceFirst("(?m)^package .*$", "$0\nimport com.demo.Order;");
        int[] salience = {100};
        return java.util.regex.Pattern.compile("(?m)^rule .*$").matcher(drl)
                .replaceAll(m -> java.util.regex.Matcher.quoteReplacement(
                        m.group() + "\n    salience " + salience[0]--));
    }
    static void title(String t) { System.out.println("\n==================== " + t + " ===================="); }
    static void step(String t)  { System.out.println("\n--- " + t); }
 
    static List<Order> sampleOrders() {
        return List.of(
            new Order("O1", "Asha",  "GOLD",    60000, "STORE"),
            new Order("O2", "Ravi",  "GOLD",    20000, "ONLINE"),
            new Order("O3", "Meena", "SILVER",  70000, "ONLINE"),
            new Order("O4", "John",  "REGULAR",  3000, "ONLINE"),
            new Order("O5", "Kiran", "REGULAR", 55000, "STORE"),
            new Order("O6", "Dev",   "REGULAR",  2000, "STORE"));
    }
 
    static void printOrders(List<Order> orders) {
        System.out.printf("%n  %-3s %-6s %-8s %8s %-7s %5s %-11s %6s%n",
                "ID", "Name", "Segment", "Amount", "Channel", "Disc", "Rule", "Ship");
        for (Order o : orders) {
            System.out.printf("  %-3s %-6s %-8s %8.0f %-7s %4d%% %-11s %6.0f%n",
                    o.getId(), o.getCustomerName(), o.getSegment(), o.getAmount(), o.getChannel(),
                    o.getDiscount(), o.getAppliedRule(), o.getShippingFee());
        }
    }
 
    static String compileSheet(String sheet) {   // compile the Excel decision table to DRL
    
        try (InputStream in = Main.class.getResourceAsStream(XLSX)) {
            SpreadsheetCompiler compiler = new SpreadsheetCompiler();
            return sheet == null ? compiler.compile(in, InputType.XLS)
                                 : compiler.compile(in, sheet);
        } catch (Exception e) {
            return "  (could not compile " + (sheet == null ? "workbook" : "sheet " + sheet)
                    + " on its own: " + e.getMessage() + ")";
        }
    }
 
    // ---------------- D19: Excel decision table ----------------
    static void d19() {
        title("D19 Excel decision table");
        KieSession s = dtableSession();
        List<Order> orders = sampleOrders();
        orders.forEach(s::insert);
        System.out.println("  rules fired: " + s.fireAllRules());
        printOrders(orders);
        s.dispose();
    }
 
    // ---------------- D20: DRL generated from the table ----------------
    static void d20() {
        title("D20 DRL generated from the decision table");
        System.out.println(compileSheet(null));
    }
 
    // ---------------- D21: multiple sheets and default values ----------------
    static void d21() {
        title("D21 Multiple sheets and default values");
        step("Sheet 'Discounts' only");
        System.out.println(compileSheet("Discounts"));
        step("Sheet 'Shipping' only");
        System.out.println(compileSheet("Shipping"));
 
        step("Default rows: an order that matches no specific row");
        KieSession s = dtableSession();
        Order o = new Order("O7", "Sam", "REGULAR", 1500, "PHONE");
        s.insert(o);
        System.out.println("  rules fired: " + s.fireAllRules());
        printOrders(List.of(o));
        s.dispose();
    }
 
    // ---------------- D22: DRL functions ----------------
    static void d22() {
        title("D22 DRL functions");
        KieSession s = session("funcSession");
        s.insert(new Customer("Asha", 32, 150000, 780, "GOLD"));
        s.insert(new Customer("Ravi", 41,  35000, 690, "REGULAR"));
        LoanApplication l1 = new LoanApplication("L1", "Asha", 1000000,  8.6, 120);
        LoanApplication l2 = new LoanApplication("L2", "Ravi", 2000000, 10.5, 240);
        s.insert(l1);
        s.insert(l2);
        System.out.println("  rules fired: " + s.fireAllRules());
        System.out.println("  " + l1);
        System.out.println("  " + l2);
        s.dispose();
    }
 
    // ---------------- D23: queries ----------------
    static void d23() {
        title("D23 Queries and reading results from Java");
        KieSession s = session("querySession");
        s.insert(new Customer("Asha",  32, 150000, 780, "GOLD"));
        s.insert(new Customer("Ravi",  41,  70000, 720, "GOLD"));
        s.insert(new Customer("Meena", 29,  60000, 740, "SILVER"));
        s.insert(new Customer("John",  35,  45000, 680, "REGULAR"));
        s.insert(new Order("O1", "Asha",  "GOLD",    60000, "STORE"));
        s.insert(new Order("O2", "Asha",  "GOLD",    12000, "ONLINE"));
        s.insert(new Order("O3", "Ravi",  "GOLD",    20000, "ONLINE"));
        s.insert(new Order("O4", "Meena", "SILVER",  70000, "ONLINE"));
        s.insert(new Order("O5", "John",  "REGULAR",  3000, "STORE"));
 
        step("1. query without parameters");
        for (QueryResultsRow row : s.getQueryResults("goldCustomers")) {
            System.out.println("  " + row.get("$c"));
        }
 
        step("2. query with a parameter: ordersAbove(50000)");
        QueryResults big = s.getQueryResults("ordersAbove", 50000.0);
        System.out.println("  rows: " + big.size() + ", identifiers: " + Arrays.toString(big.getIdentifiers()));
        for (QueryResultsRow row : big) {
            Order o = (Order) row.get("$o");
            System.out.println("  " + o.getId() + " " + o.getCustomerName() + " " + o.getAmount());
        }
 
        step("3. join query: ordersOfCustomer(\"Asha\")");
        for (QueryResultsRow row : s.getQueryResults("ordersOfCustomer", "Asha")) {
            System.out.println("  " + ((Customer) row.get("$c")).getName() + " -> " + ((Order) row.get("$o")).getId());
        }
 
        step("4. accumulate query: totalBySegment(\"GOLD\")");
        for (QueryResultsRow row : s.getQueryResults("totalBySegment", "GOLD")) {
            System.out.println("  GOLD total = " + row.get("$total"));
        }
 
        step("5. results produced by a rule: vipOrders before and after fireAllRules()");
        System.out.println("  before: " + s.getQueryResults("vipOrders").size());
        s.fireAllRules();
        System.out.println("  after:  " + s.getQueryResults("vipOrders").size());
 
        step("6. live query: pushed to Java as data changes");
        LiveQuery live = s.openLiveQuery("ordersAbove", new Object[]{ 50000.0 }, new ViewChangedEventListener() {
            public void rowInserted(Row row) { System.out.println("  [live] added   " + ((Order) row.get("$o")).getId()); }
            public void rowDeleted(Row row)  { System.out.println("  [live] removed " + ((Order) row.get("$o")).getId()); }
            public void rowUpdated(Row row)  { System.out.println("  [live] updated " + ((Order) row.get("$o")).getId()); }
        });
        FactHandle h = s.insert(new Order("O6", "John", "REGULAR", 80000, "ONLINE"));
        s.fireAllRules();
        s.delete(h);
        live.close();
        s.dispose();
    }
 
    // ---------------- D24: globals ----------------
    static void d24() {
        title("D24 Globals for a service and a logger");
        KieSession s = session("globalSession");
 
        NotificationService notifier = new ConsoleNotificationService();
        List<String> audit = new ArrayList<>();
        s.setGlobal("notifier", notifier);          // comment out to show the NullPointerException
        s.setGlobal("auditLog", audit);
        s.setGlobal("log", LoggerFactory.getLogger("rules"));
 
        s.insert(new Order("O1", "Asha",  "GOLD",    60000, "STORE"));
        s.insert(new Order("O2", "Ravi",  "GOLD",    20000, "ONLINE"));
        s.insert(new Order("O3", "Meena", "SILVER",  70000, "ONLINE"));
        System.out.println("  rules fired: " + s.fireAllRules());
 
        System.out.println("\n  messages sent by the service: " + notifier.sentCount());
        System.out.println("  audit log collected in Java:");
        audit.forEach(a -> System.out.println("    " + a));
        s.dispose();
    }
 
    // ---------------- D25: rule inheritance ----------------
    static void d25() {
        title("D25 Rule inheritance with extends");
        KieSession s = session("inheritSession");
        s.insert(new Customer("Asha",  32, 150000, 780, "GOLD"));
        s.insert(new Customer("Ravi",  41,  70000, 690, "GOLD"));
        s.insert(new Customer("Meena", 29,  60000, 740, "SILVER"));
        List<Order> orders = List.of(
            new Order("O1", "Asha",  "GOLD",   60000, "STORE"),
            new Order("O2", "Asha",  "GOLD",   12000, "ONLINE"),
            new Order("O3", "Ravi",  "GOLD",   20000, "ONLINE"),
            new Order("O4", "Meena", "SILVER", 70000, "ONLINE"));
        orders.forEach(s::insert);
        System.out.println("  rules fired: " + s.fireAllRules());
        printOrders(orders);
        s.dispose();
    }
}