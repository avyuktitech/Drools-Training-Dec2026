package com.avyukti.drools;

import java.util.Map;
import org.kie.api.KieServices;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieRuntimeFactory;
import org.kie.dmn.api.core.DMNContext;
import org.kie.dmn.api.core.DMNModel;
import org.kie.dmn.api.core.DMNResult;
import org.kie.dmn.api.core.DMNRuntime;

public class D27LoanDmn {

    public static void main(String[] args) {
        // 1. Get the DMN runtime from the KieBase
        KieContainer container = KieServices.Factory.get().getKieClasspathContainer();
        DMNRuntime runtime = KieRuntimeFactory
                .of(container.getKieBase("d27KBase"))
                .get(DMNRuntime.class);

        // 2. Find the model by namespace + name
        DMNModel model = runtime.getModel("https://avyukti.com/dmn/loan-approval", "Loan Approval");
        if (model == null || model.hasErrors()) {
            throw new IllegalStateException(
                    "Model problem: " + (model == null ? "not found" : model.getMessages()));
        }

        // 3. Evaluate different applicants
        run(runtime, model, "Asha", 35, 100000, 10000, "SALARIED", 15000);
        run(runtime, model, "Ravi", 42, 80000, 12000, "SELF_EMPLOYED", 20000);
        run(runtime, model, "Meena", 29, 50000, 5000, "SALARIED", 15000);
        run(runtime, model, "John", 65, 200000, 0, "SALARIED", 10000);
    }

    static void run(DMNRuntime runtime, DMNModel model, String who,
                    int age, int income, int existingEmi, String employment, int requestedEmi) {
        DMNContext ctx = runtime.newContext();
        // keys must match the DMN names exactly, spaces included
        ctx.set("Applicant", Map.of(
                "Age", age,
                "Monthly Income", income,
                "Existing EMI", existingEmi,
                "Employment Type", employment));
        ctx.set("Requested EMI", requestedEmi);

        DMNResult result = runtime.evaluateAll(model, ctx);
        if (result.hasErrors()) {
            result.getMessages().forEach(m -> System.out.println("  " + m.getText()));
        }
        System.out.println(who
                + " | EMI Ratio = " + result.getDecisionResultByName("EMI Ratio").getResult()
                + " | Risk Grade = " + result.getDecisionResultByName("Risk Grade").getResult()
                + " | Loan Decision = " + result.getDecisionResultByName("Loan Decision").getResult());
    }
}