package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.Fact;

/**
 * Un builder fluide pour créer des règles de manière programmatique.
 */
public class RuleBuilder {
    private static int totalCreatedRules = 0;
    private final List<Fact> premisses = new ArrayList<>();
    private Fact conclusion;

    RuleBuilder() {
        totalCreatedRules++;
    }

    public QuestionStatementBuilder askQuestion(String questionText) {
        return this.askQuestion(Question.of(questionText));
    }
    public QuestionStatementBuilder askQuestion(Question question) {
        return new QuestionStatementBuilder(this, question);
    }

    private String build() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(String.format("R%s : ", totalCreatedRules));
        // return Rule.parseRuleAsHumanFormat(null);
        // return new Rule(null, premisses, conclusion);
        return stringBuilder.toString();
    }

    public static class QuestionStatementBuilder {
        private final RuleBuilder parentBuilder;
        private final Question question;
        private Object expectedResponse;

        private QuestionStatementBuilder(RuleBuilder parentBuilder, Question question) {
            this.parentBuilder = parentBuilder;
            this.question = question;
        }

        public ConditionBuilder ifResponseIs(Object expectedResponse) {
            this.expectedResponse = expectedResponse;
            return new ConditionBuilder(parentBuilder, question, expectedResponse);
        }

        private String build() {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(this.parentBuilder.build());
            stringBuilder.append("IF (");
            stringBuilder.append(String.format("=%s", String.valueOf(this.expectedResponse)));
            return stringBuilder.toString();
        }
    }

    public static class ConditionBuilder {
        private final RuleBuilder parentBuilder;
        private final Question question;
        private final Object expectedResponse;

        private ConditionBuilder(RuleBuilder parentBuilder, Question question, Object expectedResponse) {
            this.parentBuilder = parentBuilder;
            this.question = question;
            this.expectedResponse = expectedResponse;
        }

        public QuestionStatementBuilder and() {
            return new QuestionStatementBuilder(parentBuilder, question);
        }

        // public ConditionBuilder or(QuestionStatementBuilder nextCondition) {
        //     return this; // TODO: gérer les combinaisons OR
        // }

        public RuleStatementBuilder then(Supplier<?> resultSupplier) {
            return new RuleStatementBuilder(parentBuilder, question, expectedResponse, resultSupplier);
        }
    }

    public static class RuleStatementBuilder {
        private final RuleBuilder parentBuilder;
        private final Question question;
        private final Object expectedResponse;
        private final Supplier<?> resultSupplier;

        private RuleStatementBuilder(RuleBuilder parentBuilder, Question question, Object expectedResponse, Supplier<?> resultSupplier) {
            this.parentBuilder = parentBuilder;
            this.question = question;
            this.expectedResponse = expectedResponse;
            this.resultSupplier = resultSupplier;
        }

        public Rule build() {
            // Convertit la question et le résultat en objets Fact
            // Fact premisse = FactsFactory.createFact(question);
            // Fact conclusion = FactsFactory.createFact(resultSupplier.get());

            // parentBuilder.premisses.add(premisse);
            // parentBuilder.conclusion = conclusion;

            // return parentBuilder.build();
            return null;
        }
    }
}
