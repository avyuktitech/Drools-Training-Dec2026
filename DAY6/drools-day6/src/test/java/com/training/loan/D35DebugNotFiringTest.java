package com.training.loan;

import static com.training.loan.support.LoanApplicationBuilder.aLoanApplication;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.Test;
import org.kie.api.runtime.KieSession;

import com.training.loan.model.LoanApplication;
import com.training.loan.support.FiredRuleTracker;
import com.training.loan.support.RuleTestSupport;

/** D35: debugging a rule that does not fire - four techniques. */
class D35DebugNotFiringTest {

    private static final String HEADER = """
            package demo;
            import com.training.loan.model.LoanApplication;
            """;

    private LoanApplication approvedPremiumApplicant() {
        LoanApplication app = aLoanApplication().withCreditScore(820).build();
        app.setStatus("APPROVED");
        return app;
    }

    // Technique 1: confirm the fact is there and see whether a match was ever created
    @Test
    void step1_ruleNeverMatches_becauseOfCaseMismatch() {
        KieSession ks = RuleTestSupport.sessionFromDrl(HEADER + """
                rule "Premium Welcome Offer"
                when
                    $a : LoanApplication( creditScore >= 800, status == "approved" )
                then
                    System.out.println( "Premium offer for " + $a.getId() );
                end
                """);
        FiredRuleTracker tracker = new FiredRuleTracker();
        ks.addEventListener(tracker);

        ks.insert(approvedPremiumApplicant());
        int fired = ks.fireAllRules();

        System.out.println("Facts in session : " + ks.getObjects());
        System.out.println("Matches created  : " + tracker.getCreated());
        assertEquals(0, fired);
        assertTrue(tracker.getCreated().isEmpty());     // never even matched
        ks.dispose();
    }

    // Technique 2: probe rules add one constraint at a time and show where matching stops
    @Test
    void step2_probeRulesFindTheBadConstraint() {
        KieSession ks = RuleTestSupport.sessionFromDrl(HEADER + """
                rule "PROBE 1 type only"
                when
                    LoanApplication()
                then
                end

                rule "PROBE 2 type + credit"
                when
                    LoanApplication( creditScore >= 800 )
                then
                end

                rule "PROBE 3 type + credit + status"
                when
                    LoanApplication( creditScore >= 800, status == "approved" )
                then
                end
                """);
        FiredRuleTracker tracker = new FiredRuleTracker();
        ks.addEventListener(tracker);

        ks.insert(approvedPremiumApplicant());
        ks.fireAllRules();

        System.out.println("Probes that fired: " + tracker.getFired());
        assertEquals(Set.of("PROBE 1 type only", "PROBE 2 type + credit"), new HashSet<>(tracker.getFired()));
        ks.dispose();                                    // PROBE 3 missing => the status constraint is the culprit
    }

    // Technique 3: matched but not fired (agenda group without focus)
    @Test
    void step3_matchedButNotFired_agendaGroupHasNoFocus() {
        KieSession ks = RuleTestSupport.sessionFromDrl(HEADER + """
                rule "Review Queue Notice"
                    agenda-group "review"
                when
                    LoanApplication( status == "APPROVED" )
                then
                end
                """);
        FiredRuleTracker tracker = new FiredRuleTracker();
        ks.addEventListener(tracker);

        ks.insert(approvedPremiumApplicant());
        int firedWithoutFocus = ks.fireAllRules();

        assertEquals(0, firedWithoutFocus);
        assertEquals(List.of("Review Queue Notice"), tracker.getCreated());   // matched ...
        assertTrue(tracker.getFired().isEmpty());                              // ... but never fired

        ks.getAgenda().getAgendaGroup("review").setFocus();
        assertEquals(1, ks.fireAllRules());
        ks.dispose();
    }

    // Technique 4: the fix - correct the literal and re-run
    @Test
    void step4_fixedRuleFires() {
        KieSession ks = RuleTestSupport.sessionFromDrl(HEADER + """
                rule "Premium Welcome Offer"
                when
                    $a : LoanApplication( creditScore >= 800, status == "APPROVED" )
                then
                    System.out.println( "Premium offer for " + $a.getId() );
                end
                """);

        ks.insert(approvedPremiumApplicant());

        assertEquals(1, ks.fireAllRules());
        ks.dispose();
    }
}