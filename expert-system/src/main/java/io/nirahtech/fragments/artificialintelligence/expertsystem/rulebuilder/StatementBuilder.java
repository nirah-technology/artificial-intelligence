package io.nirahtech.fragments.artificialintelligence.expertsystem.rulebuilder;

import java.util.List;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Question;

public class StatementBuilder {

    private final Question question;
    private final List<String> statements;

    public StatementBuilder(final Question question, final List<String> statements) {
        this.statements = statements;
        this.question = question;
    }

    public VariableBuilder and() {
        final String and = " AND ";
        this.statements.add(and);
        return new VariableBuilder(this.question, this.statements);
    }
    public VariableBuilder or() {
        final String or = " OR ";
        this.statements.add(or);
        return new VariableBuilder(this.question, this.statements);
    }
    public Builder then(String variableName, Object variableValue) {
        String questionAsString = String.format("(%s)", this.question.text());
        this.statements.add(questionAsString);
        String then = String.format(") THEN %s=%s", variableName, String.valueOf(variableValue));
        this.statements.add(then);
        final Builder builder = new Builder(this.statements);
        return builder;
        
    }
    public Builder then(String booleanVariableNameToSetToTrue) {
        String questionAsString = String.format("(%s)", this.question.text());
        this.statements.add(questionAsString);
        String then = String.format(") THEN %s", booleanVariableNameToSetToTrue);
        this.statements.add(then);
        final Builder builder = new Builder(this.statements);
        return builder;
    }
}
