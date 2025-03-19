package io.nirahtech.fragments.artificialintelligence.expertsystem.rulebuilder;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Question;

public class ScopedRulesContextBuilder {
    private static final Map<Question, Set<Integer>> PRIORITIES_PER_QUESTION = new HashMap<>();

    private final List<String> statements;

    ScopedRulesContextBuilder() {
        this.statements = new ArrayList<>();
    }

    public final VariableBuilder askQuestion(final int priority, final Question question) {
        Objects.requireNonNull(priority);
        Objects.requireNonNull(question);
        final Set<Integer> priorities;
        if (PRIORITIES_PER_QUESTION.containsKey(question)) {
            priorities = PRIORITIES_PER_QUESTION.get(question);
            if (priorities.contains(priority)) {
                throw new IllegalArgumentException("Priority must be unique");
            }
        } else {
            priorities = new HashSet<>();
            PRIORITIES_PER_QUESTION.put(question, priorities);
        }
        priorities.add(priority);
        final VariableBuilder variableBuilder = VariableBuilder.newInstance(this.statements, question);
        final String ruleOrder = String.format("R%s : ", priority);
        this.statements.add(ruleOrder);
        this.statements.add("IF (");
        return variableBuilder;
    }
}
