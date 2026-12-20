package com.avyukti.drools;

import com.avyukti.drools.model.Order;
import com.avyukti.drools.model.OrderLine;
import java.util.List;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

public class Lab15Orders {

    public static void main(String[] args) {
        KieContainer container = KieServices.Factory.get().getKieClasspathContainer();
        KieSession session = container.newKieSession("lab15Session");
        try {
            session.insert(new Order("ORD-1", List.of(
                    new OrderLine("LAPTOP", 1, 55000),
                    new OrderLine("MOUSE", 2, 700),
                    new OrderLine("BAG", 1, 1600))));
            session.insert(new Order("ORD-2", List.of(
                    new OrderLine("PEN", 10, 20),
                    new OrderLine("NOTEBOOK", 5, 60),
                    new OrderLine("PEN", 5, 20))));
            System.out.println("Rules fired: " + session.fireAllRules());
        } finally {
            session.dispose();
        }
    }
}