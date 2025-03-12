package io.nirahtech.artificialintelligence.fuzzylogic;

import java.util.List;

public class FuzzyRule {
    private final List<FuzzyExpression> antecedents;
    private final FuzzyExpression consequent;

    public FuzzyRule(List<FuzzyExpression> antecedents, FuzzyExpression consequent) {
        this.antecedents = antecedents;
        this.consequent = consequent;
    }

    public List<FuzzyExpression> getAntecedents() {
        return antecedents;
    }
    public FuzzyExpression getConsequent() {
        return consequent;
    }

    public FuzzySet apply(List<NumericValue> problems) {
        double membershipValue = 1;
        for (FuzzyExpression antecedent : antecedents) {
            double value = problems.stream()
                .filter(v -> v.getVariable().equals(antecedent.getVariable()))
                .findFirst()
                .map(NumericValue::getValue)
                .orElseThrow(() -> new IllegalArgumentException("Variable not found"));
            double antecedentMembershipValue = antecedent.getVariable()
                .findLinguisticValue(antecedent.getLinguisticValueName())
                .orElseThrow(() -> new IllegalArgumentException("Linguistic value not found"))
                .computeMembershipValue(value);
            membershipValue = Math.min(membershipValue, antecedentMembershipValue);
        }
        return consequent.getVariable()
            .getLinguisticValue(consequent.getLinguisticValueName())
            .apply(membershipValue);
    }
}
