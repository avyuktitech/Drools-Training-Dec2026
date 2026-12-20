package com.training.drools;
import com.training.drools.model.Message;
import org.kie.api.KieServices;
import org.kie.api.runtime.*;

public class App {
    public static void main(String[] args) {
        KieServices ks = KieServices.Factory.get();
        KieContainer kc = ks.getKieClasspathContainer();
        KieSession session = kc.newKieSession("ksession-rules");
        session.insert(new Message("HELLO", "Drools is alive"));
        int fired = session.fireAllRules();
        System.out.println("Rules fired: " + fired);
        session.dispose();
    }
}