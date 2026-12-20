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

/** Lab 17 (solution): one unit test per loan rule R01 - R10. */
class Lab17LoanRulesTest {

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

    private List<String> fire(LoanApplication app) {
        ksession.insert(app);
        ksession.fireAllRules();
        return tracker.getFired();
    }

    @Test
    void r01_rejectsUnderage() {
        LoanApplication app = aLoanApplication().withAge(17).build();
        assertEquals(List.of("R01 Reject Underage"), fire(app));
        assertEquals("REJECTED", app.getStatus());
        assertEquals("UNDERAGE", app.getReason());
    }

    @Test
    void r02_rejectsLowCredit() {
        LoanApplication app = aLoanApplication().withCreditScore(500).build();
        assertEquals(List.of("R02 Reject Low Credit"), fire(app));
        assertEquals("LOW_CREDIT", app.getReason());
    }

    @Test
    void r03_rejectsLowIncome() {
        LoanApplication app = aLoanApplication().withAnnualIncome(20_000).withLoanAmount(50_000).build();
        assertEquals(List.of("R03 Reject Low Income"), fire(app));
        assertEquals("LOW_INCOME", app.getReason());
    }

    @Test
    void r04_rejectsExcessiveLoan() {
        LoanApplication app = aLoanApplication().withAnnualIncome(80_000).withLoanAmount(500_000).build();
        assertEquals(List.of("R04 Reject Excessive Loan"), fire(app));
        assertEquals("LOAN_TOO_HIGH", app.getReason());
    }

    @Test
    void r05_flagsSenior() {
        LoanApplication app = aLoanApplication().withAge(70).build();
        assertTrue(fire(app).contains("R05 Flag Senior Applicant"));
        assertTrue(app.isFlagged());
    }

    @Test
    void r06_sendsHighValueLoanToReview() {
        LoanApplication app = aLoanApplication().withAnnualIncome(300_000).withLoanAmount(1_000_000).build();
        assertTrue(fire(app).contains("R06 Manual Review High Value"));
        assertEquals("REVIEW", app.getStatus());
        assertEquals("HIGH_VALUE", app.getReason());
    }

    @Test
    void r07_pricesPrime() {
        LoanApplication app = aLoanApplication().withCreditScore(800).build();
        assertTrue(fire(app).contains("R07 Prime Rate"));
        assertEquals(7.5, app.getInterestRate(), 0.0001);
    }

    @Test
    void r08_pricesStandard() {
        LoanApplication app = aLoanApplication().withCreditScore(700).build();
        assertTrue(fire(app).contains("R08 Standard Rate"));
        assertEquals(9.5, app.getInterestRate(), 0.0001);
    }

    @Test
    void r09_pricesSubprime() {
        LoanApplication app = aLoanApplication().withCreditScore(600).build();
        assertTrue(fire(app).contains("R09 Subprime Rate"));
        assertEquals(12.5, app.getInterestRate(), 0.0001);
    }

    @Test
    void r10_approvesCleanApplication() {
        LoanApplication app = aLoanApplication().build();
        assertTrue(fire(app).contains("R10 Approve"));
        assertEquals("APPROVED", app.getStatus());
        assertEquals("AUTO_APPROVED", app.getReason());
    }
}