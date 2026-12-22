package com.training.loan.demo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService; // For multi-threaded performance testing
import java.util.concurrent.Executors;   // For multi-threaded performance testing
import java.util.concurrent.Future;   // For multi-threaded performance testing

import com.training.loan.model.LoanApplication;
import com.training.loan.model.LoanDecision;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.StatelessKieSession;

/** D46: one call = one decision, the way a REST endpoint uses rules. */
public class D46StatelessDemo {

    public static void main(String[] args) throws Exception {
        KieContainer container = RulesLoader.loadDefault();
        System.out.println("Rules version: " + container.getReleaseId());

        System.out.println("\n--- Three separate calls ---");
        System.out.println(evaluate(container,
                new LoanApplication("APP-1", 35, 100000, 10000, 600000, 36, 780)));
        System.out.println(evaluate(container,
                new LoanApplication("APP-2", 19, 30000, 5000, 600000, 36, 600)));
        System.out.println(evaluate(container,
                new LoanApplication("APP-3", 40, 90000, 0, 500000, 36, 680)));

        System.out.println("\n--- 1000 calls on 8 threads, one shared KieContainer ---");
        ExecutorService threads = Executors.newFixedThreadPool(8);
        List<Future<Boolean>> results = new ArrayList<>();
        for (int i = 0; i < 1000; i++) {
            final int n = i;
            Callable<Boolean> call = () -> {
                boolean good = n % 2 == 0;
                LoanDecision d = evaluate(container,
                        new LoanApplication("T-" + n, 35, 100000, 0, 600000, 36, good ? 780 : 600));
                return d.getStatus().equals(good ? "APPROVED" : "REJECTED");
            };
            results.add(threads.submit(call));
        }
        int correct = 0;
        for (Future<Boolean> r : results) {
            if (r.get()) {
                correct++;
            }
        }
        threads.shutdown();
        System.out.println("Correct decisions: " + correct + " of 1000");
    }

    static LoanDecision evaluate(KieContainer container, LoanApplication application) {
        LoanDecision decision = new LoanDecision();
        decision.setApplicationId(application.getApplicationId());
        StatelessKieSession session = container.newStatelessKieSession("loanStateless");
        session.execute(Arrays.asList(application, decision));   // insert, fire and dispose
        return decision;
    }
}