package com.training.loan.support;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.kie.api.event.rule.AfterMatchFiredEvent;
import org.kie.api.event.rule.BeforeMatchFiredEvent;
import org.kie.api.event.rule.DefaultAgendaEventListener;
import org.kie.api.event.rule.MatchCancelledEvent;
import org.kie.api.event.rule.MatchCreatedEvent;
import org.kie.api.event.rule.ObjectDeletedEvent;
import org.kie.api.event.rule.ObjectInsertedEvent;
import org.kie.api.event.rule.ObjectUpdatedEvent;
import org.kie.api.event.rule.RuleRuntimeEventListener;
import org.kie.api.runtime.rule.Match;

/** Step-by-step audit log of everything the engine does: inserts, matches, firings, updates. */
public class AuditTrail extends DefaultAgendaEventListener implements RuleRuntimeEventListener {

    private final List<String> lines = new ArrayList<>();
    private int step = 0;
    private String currentRule = "(outside any rule)";

    private void log(String text) {
        lines.add(String.format("%02d | %s", ++step, text));
    }

    private static String facts(Match match) {
        return match.getObjects().toString();
    }

    // ---- agenda events ----
    @Override
    public void matchCreated(MatchCreatedEvent e) {
        log("MATCH   " + e.getMatch().getRule().getName() + "  " + facts(e.getMatch()));
    }

    @Override
    public void matchCancelled(MatchCancelledEvent e) {
        log("CANCEL  " + e.getMatch().getRule().getName() + "  cause=" + e.getCause());
    }

    @Override
    public void beforeMatchFired(BeforeMatchFiredEvent e) {
        currentRule = e.getMatch().getRule().getName();
        log("FIRING  " + currentRule);
    }

    @Override
    public void afterMatchFired(AfterMatchFiredEvent e) {
        log("FIRED   " + e.getMatch().getRule().getName());
        currentRule = "(outside any rule)";
    }

    // ---- working memory events ----
    @Override
    public void objectInserted(ObjectInsertedEvent e) {
        log("INSERT  " + e.getObject() + "  by " + currentRule);
    }

    @Override
    public void objectUpdated(ObjectUpdatedEvent e) {
        log("UPDATE  " + e.getObject() + "  by " + currentRule);
    }

    @Override
    public void objectDeleted(ObjectDeletedEvent e) {
        log("DELETE  " + e.getOldObject() + "  by " + currentRule);
    }

    // ---- helpers for assertions ----
    public List<String> getLines() {
        return Collections.unmodifiableList(new ArrayList<>(lines));
    }

    public boolean contains(String token) {
        return lines.stream().anyMatch(l -> l.contains(token));
    }

    public long count(String token) {
        return lines.stream().filter(l -> l.contains(token)).count();
    }

    public void print() {
        System.out.println("---------------- AUDIT TRAIL ----------------");
        lines.forEach(System.out::println);
        System.out.println("---------------------------------------------");
    }
}