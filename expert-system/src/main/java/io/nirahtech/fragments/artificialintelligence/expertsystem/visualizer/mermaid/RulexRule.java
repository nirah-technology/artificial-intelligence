package io.nirahtech.fragments.artificialintelligence.expertsystem.visualizer.mermaid;

import java.util.ArrayList;
import java.util.List;

public class RulexRule {
    String name;
    List<Condition> conditions;
    String conclusion;
    String question;

    public RulexRule(String name) {
        this.name = name;
        this.conditions = new ArrayList<>();
    }

    @Override
    public String toString() {
        return "RulexRule [name=" + name + ", conditions=" + conditions + ", conclusion=" + conclusion + ", question="
                + question + "]";
    }

    
}
