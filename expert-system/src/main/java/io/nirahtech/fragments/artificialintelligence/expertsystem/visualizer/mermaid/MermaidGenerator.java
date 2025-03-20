package io.nirahtech.fragments.artificialintelligence.expertsystem.visualizer.mermaid;

import java.util.List;
import java.util.Map;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Rule;
import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.Fact;

public class MermaidGenerator {
    private Map<String, List<Edge>> graph;
    private List<Rule> rules;

    public MermaidGenerator(Map<String, List<Edge>> graph, List<Rule> rules) {
        this.graph = graph;
        this.rules = rules;
    }

    public String generate() {
        StringBuilder mermaidCode = new StringBuilder();
        mermaidCode.append("graph TD\n");

        // Ajouter les noeuds
        for (Rule rule : rules) {
            String label = rule.getName();
            for (Fact fact : rule.getPremisses()) {
                if (fact.getQuestion() != null) {
                    label += ": " + fact.getQuestion();
                }
            }
            mermaidCode.append("    ").append(rule.getName()).append("[\"").append(label).append("\"]\n");
        }

        // Ajouter les arêtes
        for (Map.Entry<String, List<Edge>> entry : graph.entrySet()) {
            String sourceRule = entry.getKey();
            for (Edge edge : entry.getValue()) {
                mermaidCode.append("    ").append(sourceRule).append(" --> |\"").append(edge.label).append("\"| ").append(edge.target).append("\n");
            }
        }

        mermaidCode.append("    classDef success fill:#d1f0d1,stroke:#176f17\n");
        mermaidCode.append("    classDef failure fill:#f0d1d1,stroke:#6f1717\n");
        mermaidCode.append("    class R2,R3,R5,R7,R8,R9,R10,R11 success\n");
        mermaidCode.append("    class R4 failure\n");

        return mermaidCode.toString();
    }
}
