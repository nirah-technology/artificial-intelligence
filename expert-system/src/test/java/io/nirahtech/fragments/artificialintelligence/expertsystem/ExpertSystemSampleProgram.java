package io.nirahtech.fragments.artificialintelligence.expertsystem;

import io.nirahtech.fragments.artificialintelligence.expertsystem.rulebuilder.ScopedRulesContextBuilder;
import io.nirahtech.fragments.artificialintelligence.expertsystem.utils.Log;

public class ExpertSystemSampleProgram {

    private static final Log LOGGER = Log.getLogger(ExpertSystemSampleProgram.class);

    public static void main(String[] args) {
        ExpertSystemSampleProgram app = new ExpertSystemSampleProgram();
        app.run();
    }

    public void run() {
        ScopedRulesContextBuilder context = Rule.builder().newContext();
        Rule rule1 = context
                .askQuestion(1, Question.of("Quel est le nombre de cotés?"))
                .ifVariable("Cotes")
                .isEqualsTo(3)
                .then("triangle")
                .build();

        Rule rule2 = context
                .askQuestion(2, Question.of("La figure a-t-elle au moins un angle droit ?"))
                .ifVariable("Triangle")
                .isEqualsTo(true)
                .and()
                .ifVariable("Angle Droit")
                .isEqualsTo(true)
                .then("Triangle Rectangle")
                .build();
                
    }

}
