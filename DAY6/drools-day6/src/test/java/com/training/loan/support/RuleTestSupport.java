package com.training.loan.support;

import org.kie.api.io.ResourceType;
import org.kie.api.runtime.KieSession;
import org.kie.internal.io.ResourceFactory;
import org.kie.internal.utils.KieHelper;

/** Builds small, isolated, in-memory KieSessions for unit tests (no kmodule.xml needed). */
public final class RuleTestSupport {

    private RuleTestSupport() {
    }

    /** Compile one or more DRL files from the classpath into a fresh session. */
    public static KieSession sessionFromClasspath(String... drlResources) {
        KieHelper helper = new KieHelper();
        for (String resource : drlResources) {
            helper.addResource(ResourceFactory.newClassPathResource(resource), ResourceType.DRL);
        }
        return helper.build().newKieSession();
    }

    /** Compile DRL text held in a Java String into a fresh session. */
    public static KieSession sessionFromDrl(String drl) {
        return new KieHelper().addContent(drl, ResourceType.DRL).build().newKieSession();
    }
}