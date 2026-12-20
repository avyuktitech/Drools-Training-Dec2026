package com.training.loan;

import static com.training.loan.support.LoanApplicationBuilder.aLoanApplication;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.kie.api.runtime.KieSession;

import com.training.loan.support.RuleTestSupport;

/** D37: three classic pitfalls - type mismatch, null fields, missing no-loop. */
class D37PitfallsTest {

    private static final String HEADER = """
            package demo;
            import com.training.loan.model.LoanApplication;
            """;

    /** Looks like a LoanApplication, but it is a different class - rules will ignore it. */
    public static class LoanRequestDto {
        public int getAge() { return 17; }
        public String getStatus() { return "NEW"; }
    }

    // ---------- Pitfall 1: type mismatch ----------
    @Test
    void pitfall1_wrongFactTypeIsSilentlyIgnored() {
        KieSession ks = RuleTestSupport.sessionFromClasspath("rules/loan-rules.drl");

        ks.insert(new LoanRequestDto());
        int firedForDto = ks.fireAllRules();
        System.out.println("Fact class in session: " + ks.getObjects().iterator().next().getClass().getName());

        assertEquals(0, firedForDto);                    // no error, no warning - just nothing

        ks.insert(aLoanApplication().withAge(17).build());
        assertEquals(1, ks.fireAllRules());              // the right type fires R01
        ks.dispose();
    }

    // ---------- Pitfall 2: null fields ----------
    @Test
    void pitfall2_negativeComparisonMatchesNull() {
        KieSession ks = RuleTestSupport.sessionFromDrl(HEADER + """
                rule "Employment Bonus (buggy)"
                when
                    LoanApplication( employmentType != "SELF_EMPLOYED" )
                then
                end
                """);

        ks.insert(aLoanApplication().withEmploymentType(null).build());

        assertEquals(1, ks.fireAllRules());              // surprise: null != "SELF_EMPLOYED" is true
        ks.dispose();
    }

    @Test
    void pitfall2_fixedWithNullGuard() {
        KieSession ks = RuleTestSupport.sessionFromDrl(HEADER + """
                rule "Employment Bonus (fixed)"
                when
                    LoanApplication( employmentType != null, employmentType != "SELF_EMPLOYED" )
                then
                end
                """);

        ks.insert(aLoanApplication().withEmploymentType(null).build());

        assertEquals(0, ks.fireAllRules());
        ks.dispose();
    }

    // ---------- Pitfall 3: missing no-loop ----------
    private static final String LOOP_RULE = HEADER + """
            rule "Bump Rate"
                %s
            when
                $a : LoanApplication( interestRate >= 0 )
            then
                modify( $a ) { setInterestRate( $a.getInterestRate() + 0.1 ) }
            end
            """;

    @Test
    void pitfall3_withoutNoLoop_ruleReactivatesItself() {
        KieSession ks = RuleTestSupport.sessionFromDrl(LOOP_RULE.formatted(""));

        ks.insert(aLoanApplication().build());
        int fired = ks.fireAllRules(25);                 // safety cap: without it this test never ends

        assertEquals(25, fired);                         // hit the cap = runaway loop
        ks.dispose();
    }

    @Test
    void pitfall3_withNoLoop_ruleFiresOnce() {
        KieSession ks = RuleTestSupport.sessionFromDrl(LOOP_RULE.formatted("no-loop true"));

        ks.insert(aLoanApplication().build());
        int fired = ks.fireAllRules(25);

        assertEquals(1, fired);
        ks.dispose();
    }
}