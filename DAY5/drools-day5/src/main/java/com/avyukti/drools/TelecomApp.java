package com.avyukti.drools;

import com.avyukti.drools.model.Recharge;
import com.avyukti.drools.model.TelecomCustomer;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

public class TelecomApp {

    public static void main(String[] args) {
        KieContainer container = KieServices.Factory.get().getKieClasspathContainer();
        KieSession session = container.newKieSession("telecomSession");
        try {
            // id, name, type, years, data limit, data used, overdue days
            session.insert(new TelecomCustomer("C1", "Asha",  "PREPAID",  6, 60, 52, 0));
            session.insert(new TelecomCustomer("C2", "Ravi",  "POSTPAID", 2, 100, 90, 45));
            session.insert(new TelecomCustomer("C3", "Meena", "PREPAID",  1, 30, 5, 0));
            session.insert(new TelecomCustomer("C4", "John",  "POSTPAID", 8, 100, 95, 0));
            session.insert(new TelecomCustomer("C5", "Ramesh",  "POSTPAID", 8, 100, 95, 0));
            session.insert(new TelecomCustomer("C6", "Suresh",  "POSTPAID", 8, 100, 95, 0));
            session.insert(new TelecomCustomer("C7", "Kiran",  "POSTPAID", 8, 100, 95, 0));
            session.insert(new TelecomCustomer("C8", "Anita",  "POSTPAID", 8, 100, 95, 0));
            session.insert(new TelecomCustomer("C9", "Vikram",  "POSTPAID", 8, 100, 95, 0));


            session.insert(new Recharge("C1", 599));
            session.insert(new Recharge("C1", 599));
            session.insert(new Recharge("C1", 599));
            session.insert(new Recharge("C2", 599));
            session.insert(new Recharge("C2", 599));
            session.insert(new Recharge("C2", 599));
            session.insert(new Recharge("C3", 599));
            session.insert(new Recharge("C4", 599));
            session.insert(new Recharge("C5", 599));
            session.insert(new Recharge("C6", 599));
            session.insert(new Recharge("C7", 599));
            session.insert(new Recharge("C8", 599));
            session.insert(new Recharge("C9", 599));

            System.out.println("Rules fired: " + session.fireAllRules());
        } finally {
            session.dispose();
        }
    }
}