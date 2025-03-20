package io.nirahtech.fragments.artificialintelligence.expertsystem.visualizer.mermaid;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Rule;
import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.Fact;

public class GraphGenerator {
    private Map<String, List<Edge>> graph;
    private List<Rule> rules;

    public GraphGenerator(List<Rule> rules) {
        this.rules = rules;
        this.graph = new HashMap<>();
    }

    public Map<String, List<Edge>> generate() {
        // Initialiser le graphe avec les noms de toutes les règles comme clés
        for (Rule rule : rules) {
            graph.put(rule.getName(), new ArrayList<>());
        }

        // Parcourir les règles pour créer les arêtes
        for (Rule rule : rules) {
            for (Fact condition : rule.getPremisses()) {
                String label = "";
                if (condition.getValue() != null) {
                    label += condition.getName() + condition.getValue();
                } else {
                    label += condition.getName();
                }
                if (condition.getQuestion() != null) {
                    label += " (" + condition.getQuestion() + ")";
                }
                
                if (label.isEmpty()) {
                    label = " ";
                }
                
                for (Rule targetRule : rules) {
                    if (targetRule.getName().equals(rule.getConclusion().getName())) {
                        graph.get(rule.getName()).add(new Edge(label, targetRule.getName()));
                    }
                }
            }
        }
        return graph;
    }

    public void printGraph() {
        for (Rule rule : rules) {
            System.out.println("Rule: " + rule.getName());
            List<Edge> edges = graph.get(rule.getName());
            if (edges != null) {
                for (Edge edge : edges) {
                    System.out.println("  Edge: " + edge.label + " -> " + edge.target);
                }
            }
        }
    }
}
