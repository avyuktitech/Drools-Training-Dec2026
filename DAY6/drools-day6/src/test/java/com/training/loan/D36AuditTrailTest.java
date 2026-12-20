package com.training.loan;

import static com.training.loan.support.LoanApplicationBuilder.aLoanApplication;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.kie.api.event.rule.AgendaEventListener;
import org.kie.api.event.rule.RuleRuntimeEventListener;
import org.kie.api.runtime.KieSession;

import com.training.loan.model.LoanApplication;
import com.training.loan.support.AuditTrail;
import com.training.loan.support.RuleTestSupport;

/** D36: audit trail of rule firing using agenda + working-memory listeners. */
class D36AuditTrailTest {

    @Test
    void auditTrailShowsEveryStepForASeniorApplicant() {
        KieSession ks = RuleTestSupport.sessionFromClasspath("rules/loan-rules.drl");
        AuditTrail trail = new AuditTrail();
        ks.addEventListener((AgendaEventListener) trail);
        ks.addEventListener((RuleRuntimeEventListener) trail);

        LoanApplication app = aLoanApplication().withAge(65).build();
        ks.insert(app);
        ks.fireAllRules();
        trail.print();

        assertTrue(trail.contains("FIRED   R08 Standard Rate"));
        assertTrue(trail.contains("FIRED   R05 Flag Senior Applicant"));
        assertTrue(trail.contains("FIRED   R10 Approve"));
        assertEquals(3, trail.count("FIRED   "));
        assertTrue(trail.contains("UPDATE"));
        ks.dispose();
    }

    @Test
    void auditTrailShowsCancelledMatchesForARejectedApplicant() {
        KieSession ks = RuleTestSupport.sessionFromClasspath("rules/loan-rules.drl");
        AuditTrail trail = new AuditTrail();
        ks.addEventListener((AgendaEventListener) trail);
        ks.addEventListener((RuleRuntimeEventListener) trail);

        ks.insert(aLoanApplication().withAge(17).build());
        ks.fireAllRules();
        trail.print();

        assertTrue(trail.contains("FIRED   R01 Reject Underage"));
        assertTrue(trail.contains("CANCEL"));           // pricing matches were withdrawn after rejection
        assertEquals(1, trail.count("FIRED   "));
        ks.dispose();
    }
}