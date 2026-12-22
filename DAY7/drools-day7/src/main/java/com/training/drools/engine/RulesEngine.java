package com.training.drools.engine;

import com.training.drools.model.LoanApplication;
import org.kie.api.KieBase;
import org.kie.api.builder.Message;
import org.kie.api.builder.Results;
import org.kie.api.event.rule.AgendaEventListener;
import org.kie.api.io.ResourceType;
import org.kie.api.runtime.KieSession;
import org.kie.internal.io.ResourceFactory;
import org.kie.internal.utils.KieHelper;

import java.util.List;

public final class RulesEngine {

    private final KieBase kieBase;

    /** @param drlClasspath e.g. "rules/loan-v1.drl" */
    public RulesEngine(String drlClasspath) {
        this.kieBase = build(drlClasspath);
    }

    public static KieBase build(String drlClasspath) {
        KieHelper helper = new KieHelper();
        helper.addResource(ResourceFactory.newClassPathResource(
                drlClasspath, RulesEngine.class.getClassLoader()), ResourceType.DRL);
        Results results = helper.verify();
        if (results.hasMessages(Message.Level.ERROR)) {
            throw new IllegalStateException("DRL errors in " + drlClasspath + ": " + results.getMessages());
        }
        return helper.build();
    }

    public KieBase kieBase() { return kieBase; }

    /** Runs the rules; decisions are written back into the given applications. */
    public void decide(List<LoanApplication> apps, AgendaEventListener... listeners) {
        KieSession session = kieBase.newKieSession();
        try {
            for (AgendaEventListener l : listeners) session.addEventListener(l);
            apps.forEach(session::insert);
            session.fireAllRules();
        } finally {
            session.dispose();
        }
    }
}