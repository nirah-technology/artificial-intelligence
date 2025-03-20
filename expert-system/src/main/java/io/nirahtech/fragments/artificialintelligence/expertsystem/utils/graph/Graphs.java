package io.nirahtech.fragments.artificialintelligence.expertsystem.utils.graph;

import java.util.List;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Rule;

public class Graphs {
    private Graphs() {

    }
    public static Graph<Rule> generateGraphOfRules(List<Rule> rules) {
        final RulesGraphGenerator generator = new RulesGraphGenerator();
        return generator.generate(rules);
    }

    public static String generateMermaidGraphOfRules(List<Rule> rules) {
        return MermaidGraphGenerator.generate(generateGraphOfRules(rules));
    }

}
