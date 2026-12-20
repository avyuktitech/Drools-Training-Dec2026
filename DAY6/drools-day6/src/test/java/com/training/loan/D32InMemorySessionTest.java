package com.training.loan;

import static com.training.loan.support.LoanApplicationBuilder.aLoanApplication;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.kie.api.runtime.KieSession;

import com.training.loan.model.LoanApplication;
import com.training.loan.support.RuleTestSupport;

/** D32: JUnit 5 test using an in-memory KieSession (a fresh session per test). */
class D32InMemorySessionTest {

    private KieSession ksession;

    @BeforeEach
    void setUp() {
        ksession = RuleTestSupport.sessionFromClasspath("rules/loan-rules.drl");
    }

    @AfterEach
    void tearDown() {
        ksession.dispose();
    }

    @Test
    void underageApplicantIsRejected() {
        // Arrange
        LoanApplication app = aLoanApplication().withAge(17).build();

        // Act
        ksession.insert(app);
        int fired = ksession.fireAllRules();

        // Assert
        assertEquals(1, fired);
        assertEquals("REJECTED", app.getStatus());
        assertEquals("UNDERAGE", app.getReason());
    }

    @Test
    void goodApplicantIsApprovedAtStandardRate() {
        LoanApplication app = aLoanApplication().build();   // all defaults

        ksession.insert(app);
        ksession.fireAllRules();

        assertEquals("APPROVED", app.getStatus());
        assertEquals(9.5, app.getInterestRate(), 0.0001);
        assertEquals("AUTO_APPROVED", app.getReason());
    }

    @Test
    void factsStayInWorkingMemoryAfterFiring() {
        ksession.insert(aLoanApplication().build());
        ksession.fireAllRules();

        assertEquals(1, ksession.getFactCount());
    }

    @Test
    void ruleCanBeTestedFromInlineDrlWithNoFiles() {
        String drl = """
                package demo;
                import com.training.loan.model.LoanApplication;

                rule "Tiny Underage Rule"
                when
                    $a : LoanApplication( age < 18 )
                then
                    $a.setStatus( "REJECTED" );
                end
                """;
        KieSession inline = RuleTestSupport.sessionFromDrl(drl);
        LoanApplication app = aLoanApplication().withAge(10).build();

        inline.insert(app);
        inline.fireAllRules();
        inline.dispose();

        assertEquals("REJECTED", app.getStatus());
    }
}