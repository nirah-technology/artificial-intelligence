package io.nirahtech.fragments.artificialintelligence.expertsystem.utils.graph;

import java.util.List;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Rule;

public class MermaidGraphGenerator {
    private MermaidGraphGenerator() {

    }

    public static String generate(List<Rule> rules) {
        return generate(Graphs.generateGraphOfRules(rules));
    }

    public static String generate(Graph<?> graph) {

    }
}
