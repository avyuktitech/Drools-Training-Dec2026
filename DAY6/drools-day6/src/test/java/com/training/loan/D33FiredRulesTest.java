package com.training.loan;

import static com.training.loan.support.LoanApplicationBuilder.aLoanApplication;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.kie.api.runtime.KieSession;

import com.training.loan.model.LoanApplication;
import com.training.loan.support.FiredRuleTracker;
import com.training.loan.support.RuleTestSupport;

/** D33: asserting WHICH rules fired (listener) and isolating rules (agenda filter). */
class D33FiredRulesTest {

    private KieSession ksession;
    private FiredRuleTracker tracker;

    @BeforeEach
    void setUp() {
        ksession = RuleTestSupport.sessionFromClasspath("rules/loan-rules.drl");
        tracker = new FiredRuleTracker();
        ksession.addEventListener(tracker);
    }

    @AfterEach
    void tearDown() {
        ksession.dispose();
    }

    @Test
    void standardApplicant_firesRateRuleThenApprove() {
        ksession.insert(aLoanApplication().build());
        ksession.fireAllRules();

        assertEquals(List.of("R08 Standard Rate", "R10 Approve"), tracker.getFired());
    }

    @Test
    void seniorApplicant_isFlaggedBetweenPricingAndApproval() {
        LoanApplication app = aLoanApplication().withAge(65).build();
        ksession.insert(app);
        ksession.fireAllRules();

        assertEquals(List.of("R08 Standard Rate", "R05 Flag Senior Applicant", "R10 Approve"),
                tracker.getFired());
        assertTrue(app.isFlagged());
    }

    @Test
    void agendaFilter_letsOnlyRejectionRulesRun_onGoodApplicant() {
        LoanApplication app = aLoanApplication().build();
        ksession.insert(app);

        int fired = ksession.fireAllRules(match -> match.getRule().getName().contains("Reject"));

        assertEquals(0, fired);
        assertEquals("NEW", app.getStatus());          // pricing + approval were filtered out
        assertEquals(0.0, app.getInterestRate(), 0.0001);
    }

    @Test
    void agendaFilter_isolatesOneRule_onUnderageApplicant() {
        LoanApplication app = aLoanApplication().withAge(17).build();
        ksession.insert(app);

        int fired = ksession.fireAllRules(match -> match.getRule().getName().equals("R01 Reject Underage"));

        assertEquals(1, fired);
        assertEquals(List.of("R01 Reject Underage"), tracker.getFired());
    }
}