package com.training.loan;

import static com.training.loan.support.LoanApplicationBuilder.aLoanApplication;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.kie.api.runtime.KieSession;

import com.training.loan.model.LoanApplication;
import com.training.loan.support.RuleTestSupport;

/** D34: boundary values (age 17/18/65, income, credit tiers) with parameterised tests. */
class D34BoundaryTest {

    private KieSession ksession;

    @BeforeEach
    void setUp() {
        ksession = RuleTestSupport.sessionFromClasspath("rules/loan-rules.drl");
    }

    @AfterEach
    void tearDown() {
        ksession.dispose();
    }

    private LoanApplication run(LoanApplication app) {
        ksession.insert(app);
        ksession.fireAllRules();
        return app;
    }

    @ParameterizedTest(name = "age {0} -> {1}")
    @CsvSource({ "16, REJECTED", "17, REJECTED", "18, APPROVED", "19, APPROVED", "64, APPROVED", "65, APPROVED" })
    void ageBoundary_underageRejection(int age, String expectedStatus) {
        LoanApplication app = run(aLoanApplication().withAge(age).build());

        assertEquals(expectedStatus, app.getStatus());
    }

    @ParameterizedTest(name = "age {0} -> flagged={1}")
    @CsvSource({ "17, false", "18, false", "64, false", "65, true", "66, true" })
    void ageBoundary_seniorFlag(int age, boolean expectedFlag) {
        LoanApplication app = run(aLoanApplication().withAge(age).build());

        assertEquals(expectedFlag, app.isFlagged());
    }

    @ParameterizedTest(name = "income {0} -> {1}")
    @CsvSource({ "24999, REJECTED", "25000, APPROVED", "25001, APPROVED" })
    void incomeBoundary(double income, String expectedStatus) {
        LoanApplication app = run(aLoanApplication()
                .withAnnualIncome(income)
                .withLoanAmount(100_000)        // keep loan <= 5 x income so only the income rule is in play
                .build());

        assertEquals(expectedStatus, app.getStatus());
    }

    @ParameterizedTest(name = "credit {0} -> {1}, rate {2}")
    @CsvSource({
            "549, REJECTED, 0.0",
            "550, APPROVED, 12.5",
            "649, APPROVED, 12.5",
            "650, APPROVED, 9.5",
            "749, APPROVED, 9.5",
            "750, APPROVED, 7.5"
    })
    void creditScoreBoundaries(int score, String expectedStatus, double expectedRate) {
        LoanApplication app = run(aLoanApplication().withCreditScore(score).build());

        assertEquals(expectedStatus, app.getStatus());
        assertEquals(expectedRate, app.getInterestRate(), 0.0001);
    }

    // Equivalence class: every prime-tier score should behave like 750
    @ParameterizedTest(name = "prime tier score {0}")
    @ValueSource(ints = { 750, 800, 850 })
    void equivalenceClass_primeTier(int score) {
        LoanApplication app = run(aLoanApplication().withCreditScore(score).build());

        assertEquals(7.5, app.getInterestRate(), 0.0001);
    }
}