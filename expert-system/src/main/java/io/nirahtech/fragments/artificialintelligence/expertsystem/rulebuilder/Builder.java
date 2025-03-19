package io.nirahtech.fragments.artificialintelligence.expertsystem.rulebuilder;

import java.util.List;
import java.util.stream.Collectors;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Rule;

public final class Builder {

    private final List<String> statements;
    private Runnable onEvaluationSucceededCallback;
    
    Builder(final List<String> statements) {
        this.statements = statements;
    }

    public final Builder onEvaluationSucceeded(final Runnable onEvaluationSucceededCallback) {
        this.onEvaluationSucceededCallback = onEvaluationSucceededCallback;
        return this;
    }

    public final Rule build() {
        final String ruleAsStringFormat = this.statements.stream().collect(Collectors.joining(""));
        final Rule rule = Rule.parseRuleAsHumanFormat(ruleAsStringFormat);
        System.out.println(this.onEvaluationSucceededCallback);
        rule.setOnEvaluationSucceededCallback(this.onEvaluationSucceededCallback);
        return rule;
    }
}
