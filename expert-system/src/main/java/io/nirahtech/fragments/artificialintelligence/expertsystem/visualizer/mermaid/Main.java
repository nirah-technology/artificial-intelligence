package io.nirahtech.fragments.artificialintelligence.expertsystem.visualizer.mermaid;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Rule;
import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.Fact;

public class Main {
    public static void main(String[] args) {
        String filePath = "src/test/resources/original.rulex"; // Remplacez par le chemin de votre fichier
        RulexParser parser = new RulexParser();
        try {
            List<Rule> rules = parser.parse(filePath);

            // Affichage des règles parsées
            for (Rule rule : rules) {
                System.out.println("Rule: " + rule.getName());
                System.out.println("  Conclusion: " + rule.getConclusion().getName());
                System.out.println("  Conditions:");
                for (Fact condition : rule.getPremisses()) {
                    System.out.println("    Fact: " + condition.getName() + ", Value: " + condition.getValue() + ", Question: " + condition.getQuestion());
                }
            }

            GraphGenerator generator = new GraphGenerator(rules);
            Map<String, List<Edge>> graph = generator.generate();
            generator.printGraph();

            MermaidGenerator mermaidGenerator = new MermaidGenerator(graph, rules);
            String mermaidCode = mermaidGenerator.generate();
            System.out.println(mermaidCode);
            

        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
