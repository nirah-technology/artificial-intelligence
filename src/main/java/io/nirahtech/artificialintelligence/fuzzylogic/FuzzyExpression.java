package io.nirahtech.artificialintelligence.fuzzylogic;

public class FuzzyExpression {
    private final LinguisticVariable variable;
    private final String linguisticValueName;

    public FuzzyExpression(LinguisticVariable variable, String linguisticValueName) {
        this.variable = variable;
        this.linguisticValueName = linguisticValueName;
    }

    public LinguisticVariable getVariable() {
        return variable;
    }

    public String getLinguisticValueName() {
        return linguisticValueName;
    }
}
