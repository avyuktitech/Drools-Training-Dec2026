package com.avyukti.drools;

import com.avyukti.drools.model.ExpensePolicy;
import java.util.List;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

public class D30Quantifiers {

    public static void main(String[] args) {
        KieContainer container = KieServices.Factory.get().getKieClasspathContainer();
        KieSession session = container.newKieSession("d30Session");
        try {
            session.insert(new ExpensePolicy(List.of("GIFT", "ALCOHOL")));
            // this time the items are inserted as facts too
            ExpenseData.claims().forEach(claim -> {
                session.insert(claim);
                claim.getItems().forEach(session::insert);
            });
            System.out.println("Rules fired: " + session.fireAllRules());
        } finally {
            session.dispose();
        }
    }
}