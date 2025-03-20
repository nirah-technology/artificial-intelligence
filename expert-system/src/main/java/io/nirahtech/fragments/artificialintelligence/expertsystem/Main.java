package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

import io.nirahtech.fragments.artificialintelligence.expertsystem.utils.graph.Graph;
import io.nirahtech.fragments.artificialintelligence.expertsystem.utils.graph.Graphs;

public class Main {
    public static void main(String[] args) throws IOException {
        List<Rule> rules = new ArrayList<>();
        Files.readAllLines(new File("src/test/resources/assistance-rules/account-assistance-scenario.rules.txt").toPath()).forEach(line -> {
            rules.add(Rule.parseRuleAsHumanFormat(line));
        });
        final Graph<Rule> graphOfRules = Graphs.generateGraphOfRules(rules);
        System.out.println(graphOfRules);
    }
}
