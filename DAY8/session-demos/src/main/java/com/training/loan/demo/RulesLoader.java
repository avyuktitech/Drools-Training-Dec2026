package com.training.loan.demo;

import java.io.File;

import org.kie.api.KieServices;
import org.kie.api.builder.KieModule;
import org.kie.api.runtime.KieContainer;

/** Loads a kjar from the rules-repo folder. */
public final class RulesLoader {

    private RulesLoader() {
    }

    public static KieContainer load(String kjarPath) {
        File kjar = new File(kjarPath);
        if (!kjar.isFile()) {
            throw new IllegalArgumentException("kjar not found: " + kjar.getAbsolutePath());
        }
        KieServices ks = KieServices.Factory.get();
        KieModule module = ks.getRepository()
                .addKieModule(ks.getResources().newFileSystemResource(kjar));
        return ks.newKieContainer(module.getReleaseId(), RulesLoader.class.getClassLoader());
    }

    public static KieContainer loadDefault() {
        return load(System.getProperty("rules.jar", "rules-repo/loan-rules-1.0.0.jar"));
    }
}