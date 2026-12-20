package com.training.loan.support;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.kie.api.event.rule.AfterMatchFiredEvent;
import org.kie.api.event.rule.DefaultAgendaEventListener;
import org.kie.api.event.rule.MatchCreatedEvent;

/** Records which rules matched (created) and which actually fired, in order. */
public class FiredRuleTracker extends DefaultAgendaEventListener {

    private final List<String> created = new ArrayList<>();
    private final List<String> fired = new ArrayList<>();

    @Override
    public void matchCreated(MatchCreatedEvent event) {
        created.add(event.getMatch().getRule().getName());
    }

    @Override
    public void afterMatchFired(AfterMatchFiredEvent event) {
        fired.add(event.getMatch().getRule().getName());
    }

    public List<String> getCreated() {
        return Collections.unmodifiableList(new ArrayList<>(created));
    }

    public List<String> getFired() {
        return Collections.unmodifiableList(new ArrayList<>(fired));
    }
}

