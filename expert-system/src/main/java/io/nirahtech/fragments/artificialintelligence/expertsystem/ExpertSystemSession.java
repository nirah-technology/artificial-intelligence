package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.util.ArrayList;
import java.util.UUID;

public class ExpertSystemSession {
    private final UUID sessionId;
    private final RulesRegistry rulesRegistry;
    private final FactsRegistry factsRegistry;

    public ExpertSystemSession() {
        this.sessionId = UUID.randomUUID();
        this.rulesRegistry = new RulesRegistry();
        this.factsRegistry = new FactsRegistry(new ArrayList<>());
    }

    public UUID getSessionId() {
        return sessionId;
    }

    public RulesRegistry getRulesRegistry() {
        return rulesRegistry;
    }

    public FactsRegistry getFactsRegistry() {
        return factsRegistry;
    }
}
