package io.nirahtech.fragments.artificialintelligence.expertsystem.rulebuilder;

public final class RuleBuilder {

    public RuleBuilder() {
    }

    public final ScopedRulesContextBuilder newContext() {
        return new ScopedRulesContextBuilder();
    }
}
