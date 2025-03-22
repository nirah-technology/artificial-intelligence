package io.nirahtech.fragments.artificialintelligence.expertsystem.utils.graph;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Question;
import io.nirahtech.fragments.artificialintelligence.expertsystem.Rule;
import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.Fact;
import io.nirahtech.fragments.graphs.Graph;
import io.nirahtech.fragments.graphs.Node;

final class RulesGraphGenerator {

    private final Map<String, Set<Rule>> groupRulesByQuestion(final List<Rule> rules) {
        Objects.requireNonNull(rules);
        final Map<String, Set<Rule>> groupedRulesByQuestion = new HashMap<>();
        for (final Rule ruleThatIsAnalysing : rules) {
            ruleThatIsAnalysing.getPremisses()
                    .stream()
                    .filter(condition -> Objects.nonNull(condition.getQuestion()))
                    .findFirst()
                    .ifPresent(condition -> {
                        final Question question = condition.getQuestion();
                        if (groupedRulesByQuestion.containsKey(question.text())) {
                            groupedRulesByQuestion.get(question.text()).add(ruleThatIsAnalysing);
                        } else {
                            final Set<Rule> rulesWithSameQuestion = new HashSet<>();
                            rulesWithSameQuestion.add(ruleThatIsAnalysing);
                            groupedRulesByQuestion.put(question.text(), rulesWithSameQuestion);
                        }
                    });
        }
        return groupedRulesByQuestion;
    }

    private final Map<Fact, Set<Rule>> groupRulesByFact(final List<Rule> rules) {
        Objects.requireNonNull(rules);
        final Map<Fact, Set<Rule>> groupedRulesByFact = new HashMap<>();
        for (final Rule ruleThatIsAnalysing : rules) {
            for (Fact fact : ruleThatIsAnalysing.getPremisses()) {
                if (groupedRulesByFact.containsKey(fact)) {
                    groupedRulesByFact.get(fact).add(ruleThatIsAnalysing);
                } else {
                    final Set<Rule> rulesWithSameFact = new HashSet<>();
                    rulesWithSameFact.add(ruleThatIsAnalysing);
                    groupedRulesByFact.put(fact, rulesWithSameFact);
                }
                // if (ruleThatIsAnalysing.getConclusion() != null) {
                //     if (groupedRulesByFact.containsKey(ruleThatIsAnalysing.getConclusion())) {
                //         groupedRulesByFact.get(ruleThatIsAnalysing.getConclusion()).add(ruleThatIsAnalysing);
                //     } else {
                //         final Set<Rule> rulesWithSameConclusion = new HashSet<>();
                //         rulesWithSameConclusion.add(ruleThatIsAnalysing);
                //         groupedRulesByFact.put(ruleThatIsAnalysing.getConclusion(), rulesWithSameConclusion);
                //     }
                // }
            }
        }
        return groupedRulesByFact;
    }

    private void buildGraph(Node<Rule> node, final Map<Fact, Set<Rule>> groupedRulesByFact) {
        final Fact factConclusionUsedAsConditionsInOthersRules = node.getValue().getConclusion();
        groupedRulesByFact.entrySet()
                .stream()
                .filter(entry -> entry.getKey().getName().equals(factConclusionUsedAsConditionsInOthersRules.getName()))
                .findFirst().ifPresent(entry -> {

                    final Set<Rule> rulesWithSameConclusion = groupedRulesByFact.get(entry.getKey());
                    for (Rule ruleWithSameConclusionAsCondition : rulesWithSameConclusion) {
                        if (!node.getValue().equals(ruleWithSameConclusionAsCondition)) {
                            final Node<Rule> childNode = new Node<>(ruleWithSameConclusionAsCondition);
                            node.addChild(childNode);
                            // graph.addNode(node);
                            buildGraph(childNode, groupedRulesByFact);
                        }
                    }
                });
    }

    final Graph<Rule> generate(final Collection<Rule> rules) {
        Objects.requireNonNull(rules);
        final List<Rule> rulesToAnalyse = new ArrayList<>(rules);
        final Graph<Rule> graph = new Graph<>();

        if (!rulesToAnalyse.isEmpty()) {
            final Rule startingRule = rulesToAnalyse.stream()
                    .min((r1, r2) -> Integer.compare(r1.getPriorityLevel(), r2.getPriorityLevel()))
                    .get();
    
            final Map<String, Set<Rule>> groupedRulesByQuestion = this.groupRulesByQuestion(rulesToAnalyse);
            final Map<Fact, Set<Rule>> groupedRulesByFact = this.groupRulesByFact(rulesToAnalyse);

            final String staringQuestionAsKey = startingRule.getPremisses()
                    .stream()
                    .filter(condition -> Objects.nonNull(condition.getQuestion()))
                    .findFirst()
                    .get()
                    .getQuestion().text();
            for (Rule rootRule : groupedRulesByQuestion.get(staringQuestionAsKey)) {
                Node<Rule> node = new Node<>(rootRule);
                graph.addNode(node);
                buildGraph(node, groupedRulesByFact);
            }
        }
        return graph;
    }
}
