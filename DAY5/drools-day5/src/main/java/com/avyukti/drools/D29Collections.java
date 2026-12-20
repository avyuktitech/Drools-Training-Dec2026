package com.avyukti.drools;

import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

public class D29Collections {

    public static void main(String[] args) {
        KieContainer container = KieServices.Factory.get().getKieClasspathContainer();
        KieSession session = container.newKieSession("d29Session");
        try {
            // only claims are inserted; items stay nested inside them
            ExpenseData.claims().stream()
                    .filter(claim -> !claim.getItems().isEmpty())   // CL-4 is used in D30
                    .forEach(session::insert);
            System.out.println("Rules fired: " + session.fireAllRules());
        } finally {
            session.dispose();
        }
    }
}