package io.nirahtech.fragments.artificialintelligence.expertsystem.rulebuilder;

import java.util.List;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Question;

public class ConditionOperatorBuilder {
    private static final String CONDITIONAL_PATTERN = "%s%s%s";
    private final String variableName;
    private final List<String> statements;
    private final Question question;
    ConditionOperatorBuilder(Question question, final List<String> statements, final String variableName) {
        this.statements = statements;
        this.variableName = variableName;
        this.question = question;
    }

    public StatementBuilder isEqualsTo(Object value) {
        final String condition = String.format(CONDITIONAL_PATTERN, variableName, "=", String.valueOf(value));
        this.statements.add(condition);
        return new StatementBuilder(this.question, this.statements);
    }

    public StatementBuilder isNot(Object value) {
        final String condition = String.format(CONDITIONAL_PATTERN, variableName, "!=", String.valueOf(value));
        this.statements.add(condition);
        return new StatementBuilder(this.question, this.statements);
    }

    public StatementBuilder isLessThan(Object value) {
        final String condition = String.format(CONDITIONAL_PATTERN, variableName, "<", String.valueOf(value));
        this.statements.add(condition);
        return new StatementBuilder(this.question, this.statements);
    }
    public StatementBuilder isGreaterThan(Object value) {
        final String condition = String.format(CONDITIONAL_PATTERN, variableName, ">", String.valueOf(value));
        this.statements.add(condition);
        return new StatementBuilder(this.question, this.statements);
    }

    public StatementBuilder isLessOrEqualsTo(Object value) {
        final String condition = String.format(CONDITIONAL_PATTERN, variableName, "<=", String.valueOf(value));
        this.statements.add(condition);
        return new StatementBuilder(this.question, this.statements);
    }
    public StatementBuilder isGreaterOrEqualsTo(Object value) {
        final String condition = String.format(CONDITIONAL_PATTERN, variableName, ">=", String.valueOf(value));
        this.statements.add(condition);
        return new StatementBuilder(this.question, this.statements);
    }
}
