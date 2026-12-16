package com.demo;
 
import java.util.*;
import org.kie.api.event.rule.*;
import org.kie.api.runtime.rule.Match;
 
public class ExecutionTracer extends DefaultAgendaEventListener {
 
    private int seq = 0;
    private final List<String> fired = new ArrayList<>();
 
    @Override public void matchCreated(MatchCreatedEvent e) {
        Match m = e.getMatch();
        System.out.printf("     queued    %-24s salience=%-4d %s%n",
                m.getRule().getName(), m.getSalience(), facts(m));
    }
 
    @Override public void matchCancelled(MatchCancelledEvent e) {
        System.out.printf("     cancelled %-24s cause=%s%n", e.getMatch().getRule().getName(), e.getCause());
    }
 
    @Override public void beforeMatchFired(BeforeMatchFiredEvent e) {
        Match m = e.getMatch();
        seq++;
        fired.add(m.getRule().getName() + " " + facts(m));
        System.out.printf("#%02d FIRING    %-24s salience=%-4d %s%n",
                seq, m.getRule().getName(), m.getSalience(), facts(m));
    }
 
    @Override public void agendaGroupPushed(AgendaGroupPushedEvent e) {
        System.out.println("     [focus] pushed " + e.getAgendaGroup().getName());
    }
 
    @Override public void agendaGroupPopped(AgendaGroupPoppedEvent e) {
        System.out.println("     [focus] popped " + e.getAgendaGroup().getName());
    }
 
    private static String facts(Match m) {
        List<String> out = new ArrayList<>();
        for (Object o : m.getObjects()) {
            out.add(o instanceof Customer c ? c.getName() : o.getClass().getSimpleName());
        }
        return out.toString();
    }
 
    public List<String> getFired() { return fired; }
}
