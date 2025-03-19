package io.nirahtech.fragments.artificialintelligence.expertsystem.rulebuilder;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Question;

public final class VariableBuilder {
    private static final Map<Question, Set<VariableBuilder>> BUILDERS_PER_QUESTION = new HashMap<>();
    private static final Map<VariableBuilder, Set<String>> VARIABLES_PER_BUILDER = new HashMap<>();

    private final Question question;
    private final List<String> statements;

    VariableBuilder(final Question question, final List<String> statements) {
        this.question = question;
        this.statements = statements;
    }

    public ConditionOperatorBuilder ifVariable(final String variableName) {
        if (!VARIABLES_PER_BUILDER.containsKey(this)) {
            VARIABLES_PER_BUILDER.put(this, new HashSet<>());
        }
        VARIABLES_PER_BUILDER.get(this).add(variableName);
        return new ConditionOperatorBuilder(question, this.statements, variableName);
    }

    static final VariableBuilder newInstance(final List<String> statements, final Question question) {
        Objects.requireNonNull(question);
        final Set<VariableBuilder> existingBuilders;
        if (!BUILDERS_PER_QUESTION.containsKey(question)) {
            existingBuilders = new HashSet<>();
            BUILDERS_PER_QUESTION.put(question, existingBuilders);
        } else {
            existingBuilders = BUILDERS_PER_QUESTION.get(question);
        }
        final VariableBuilder builderInstance = new VariableBuilder(question, statements);
        existingBuilders.add(builderInstance);
        return builderInstance;
    }
}