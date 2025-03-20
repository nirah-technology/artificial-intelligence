package io.nirahtech.fragments.artificialintelligence.expertsystem.visualizer.mermaid;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Rule;

public class RulexParser {
    public List<Rule> parse(String filePath) throws IOException {
            List<Rule> rules = new ArrayList<>();
            try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    Rule rule = Rule.parseRuleAsHumanFormat(line);
                    if (rule != null) {
                        rules.add(rule);
                    }
                }
            }
            return rules;
        }

}