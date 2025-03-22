package io.nirahtech.fragments.artificialintelligence.expertsystem.utils.graph;

import java.util.List;
import java.util.Objects;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Rule;
import io.nirahtech.fragments.graphs.Graph;
import io.nirahtech.fragments.graphs.Node;

final class MermaidGraphGenerator {
    private static final String TAB = "\t";
    private static final String NEW_LINE = "\n";

    private MermaidGraphGenerator() {

    }

    static String generate(List<Rule> rules) {
        return generate(Graphs.generateGraphOfRules(rules));
    }

    static void buildRelationships(final StringBuilder mermaidGraphBuilder, final Node<Rule> node) {
        for (Node<Rule> child : node.getChildren()) {
            node.getValue().getPremisses().stream().filter(condition -> Objects.nonNull(condition.getQuestion())).findFirst().ifPresentOrElse(fact -> {
                node.getValue().getPremisses().forEach(condition -> {
                    final String relation = String.format("%s%s[%s] --> |\"%s=%s\"| %s[%s];\n", TAB, node.getValue().getName(), fact.getQuestion().text(), condition.getName(), condition.getValue(), child.getValue().getName(), child.getValue().getConclusion().getName());
                    mermaidGraphBuilder.append(relation);
                });
            }, () -> {
                final String relation = String.format("%s%s --> %s;\n", TAB, node.getValue().getName(), child.getValue().getName());
                mermaidGraphBuilder.append(relation);

            });
            buildRelationships(mermaidGraphBuilder, child);
        }
    }

    private static void colorSolutions(final StringBuilder mermaidGraphBuilder, final Node<Rule> node) {
        if (node.getChildren().isEmpty()) {
            final String colored = String.format("%sclass %s success%s", TAB, node.getValue().getName(), NEW_LINE);
            mermaidGraphBuilder.append(colored);
        } else {
            node.getChildren().forEach(child -> {
                colorSolutions(mermaidGraphBuilder, child);
            });
        }
    }

    static String generate(Graph<Rule> graph) {
        final StringBuilder mermaidGraphBuilder = new StringBuilder();
        mermaidGraphBuilder.append("graph TD;" + NEW_LINE);
        graph.getNodes().forEach(node -> {
            buildRelationships(mermaidGraphBuilder, node);
        });
        graph.getNodes().forEach(node -> {
            colorSolutions(mermaidGraphBuilder, node);
        });

        mermaidGraphBuilder.append(String.format("%sclassDef success fill:#32a852,stroke:#ffffff%s", TAB, NEW_LINE));
        mermaidGraphBuilder.append(String.format("%sclassDef failure fill:#f0d1d1,stroke:#6f1717", TAB));
        return mermaidGraphBuilder.toString();
    }

}
