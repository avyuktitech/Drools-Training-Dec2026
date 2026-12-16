package com.training.bank;

import com.training.bank.model.*;
import org.kie.api.KieServices;
import org.kie.api.runtime.ClassObjectFilter;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * The "service layer": the only place that talks to the KIE API.
 * The rest of the application just calls these methods and never sees a rule.
 */
public final class BankEngine {

    private static final KieContainer KC = KieServices.Factory.get().getKieClasspathContainer();

    private BankEngine() { }

    /** Batch: score every loan application in one session. */
    public static List<LoanApplication> evaluateLoans(List<LoanApplication> applications) {
        KieSession session = KC.newKieSession("loan-session");
        try {
            applications.forEach(session::insert);
            session.fireAllRules();
        } finally {
            session.dispose();
        }
        return applications;
    }

    /** Stateful: keeps accounts in memory and processes one transaction at a time. */
    public static class TransactionProcessor implements AutoCloseable {
        private final KieSession session = KC.newKieSession("txn-session");

        public TransactionProcessor(Collection<Customer> customers, Collection<Account> accounts) {
            customers.forEach(session::insert);
            accounts.forEach(session::insert);
        }

        public Transaction process(Transaction t) {
            session.insert(t);
            session.fireAllRules();
            return t;
        }

        @Override public void close() { session.dispose(); }
    }

    /** Batch: scan a set of transactions for fraud. Accounts can be frozen as a side effect. */
    public static List<Alert> scanForFraud(Collection<Account> accounts, Collection<Transaction> transactions) {
        KieSession session = KC.newKieSession("fraud-session");
        try {
            accounts.forEach(session::insert);
            transactions.forEach(session::insert);
            session.fireAllRules();
            return collect(session, Alert.class);
        } finally {
            session.dispose();
        }
    }

    /** Batch: segment customers (mutates Customer.segment) and return the generated offers. */
    public static List<Offer> segmentAndOffer(Collection<Customer> customers, Collection<Account> accounts) {
        KieSession session = KC.newKieSession("offer-session");
        try {
            customers.forEach(session::insert);
            accounts.forEach(session::insert);
            session.fireAllRules();
            return collect(session, Offer.class);
        } finally {
            session.dispose();
        }
    }

    /** Cookbook session used by CookbookDemo. */
    public static void runCookbook(Collection<Customer> customers) {
        KieSession session = KC.newKieSession("cookbook-session");
        try {
            customers.forEach(session::insert);
            int fired = session.fireAllRules();
            System.out.println("  -> rules fired: " + fired);
        } finally {
            session.dispose();
        }
    }

    private static <T> List<T> collect(KieSession session, Class<T> type) {
        List<T> out = new ArrayList<>();
        for (Object o : session.getObjects(new ClassObjectFilter(type))) {
            out.add(type.cast(o));
        }
        return out;
    }
}