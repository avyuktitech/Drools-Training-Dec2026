package com.avyukti.drools;

import java.io.InputStream;
import java.util.List;
import java.util.Map;
import org.drools.template.ObjectDataCompiler;
import org.kie.api.KieBase;
import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.KieFileSystem;
import org.kie.api.builder.Message;
import org.kie.api.definition.type.FactType;
import org.kie.api.runtime.KieSession;
import org.kie.api.runtime.rule.QueryResultsRow;

public class D28TypesAndTemplates {

    public static void main(String[] args) throws Exception {
        // 1. Data for the template: one map = one generated rule
        List<Map<String, Object>> rows = List.of(
                Map.of("tier", "SILVER",   "minAmount", 5000,  "maxAmount", 20000,   "percent", 2),
                Map.of("tier", "SILVER",   "minAmount", 20000, "maxAmount", 9999999, "percent", 4),
                Map.of("tier", "GOLD",     "minAmount", 5000,  "maxAmount", 9999999, "percent", 7),
                Map.of("tier", "PLATINUM", "minAmount", 0,     "maxAmount", 9999999, "percent", 12),
                Map.of("tier", "BRONZE",   "minAmount", 0,     "maxAmount", 9999999, "percent", 1));
            

        // 2. Template + data = plain DRL text
        InputStream template =
                D28TypesAndTemplates.class.getResourceAsStream("/d28-templates/tier-discount.drt");
        String generatedDrl = new ObjectDataCompiler().compile(rows, template);
        System.out.println("===== GENERATED DRL =====\n" + generatedDrl);

        // 3. Compile the declared types together with the generated rules
        KieBase kieBase = buildKieBase(generatedDrl);

        // 4. Declared types have no Java source, so use the FactType API
        FactType purchase = kieBase.getFactType("d28", "Purchase");

        KieSession session = kieBase.newKieSession();
        try {
            session.insert(newPurchase(purchase, "C1", "Asha",  "SILVER", 12000));
            session.insert(newPurchase(purchase, "C2", "Ravi",  "GOLD", 30000));
            session.insert(newPurchase(purchase, "C3", "Meena", "PLATINUM", 800));
            session.insert(newPurchase(purchase, "C4", "John",  "SILVER", 1000));
            session.insert(newPurchase(purchase, "C4", "John",  "BRONZE", 1000));
            session.insert(newPurchase(purchase, "C5", "Jane",  "GOLD", 25000));
            session.insert(newPurchase(purchase, "C6", "Bob",   "PLATINUM", 50000));
            session.insert(newPurchase(purchase, "C7", "Alice", "BRONZE", 500));
            
            System.out.println("Rules fired: " + session.fireAllRules());
            for (QueryResultsRow row : session.getQueryResults("allDiscounts")) {
                System.out.println(row.get("$d"));
            }
        } finally {
            session.dispose();
        }
    }

    static Object newPurchase(FactType type, String id, String name, String tier,
                              double amount) throws Exception {
        Object p = type.newInstance();
        type.set(p, "customerId", id);
        type.set(p, "name", name);
        type.set(p, "tier", tier);
        type.set(p, "amount", amount);
        return p;
    }

    static KieBase buildKieBase(String generatedDrl) {
        KieServices ks = KieServices.Factory.get();
        KieFileSystem kfs = ks.newKieFileSystem();
        kfs.write(ks.getResources().newClassPathResource("d28/types.drl"));
        kfs.write("src/main/resources/d28/generated.drl", generatedDrl);
        KieBuilder builder = ks.newKieBuilder(kfs).buildAll();
        if (builder.getResults().hasMessages(Message.Level.ERROR)) {
            throw new IllegalStateException(builder.getResults().toString());
        }
        return ks.newKieContainer(builder.getKieModule().getReleaseId()).getKieBase();
    }
}