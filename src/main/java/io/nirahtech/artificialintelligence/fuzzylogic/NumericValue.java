package io.nirahtech.artificialintelligence.fuzzylogic;

public class NumericValue {
    private final LinguisticVariable variable;
    private final double value;

    public NumericValue(LinguisticVariable variable, double value) {
        this.variable = variable;
        this.value = value;
    }

    public LinguisticVariable getVariable() {
        return variable;
    }

    public double getValue() {
        return value;
    }
}
