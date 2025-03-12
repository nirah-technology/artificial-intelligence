package io.nirahtech.artificialintelligence.fuzzylogic;

public class LinguisticValue {
    private final String name;
    private final FuzzySet fuzzySet;

    public LinguisticValue(String name, FuzzySet fuzzySet) {
        this.name = name;
        this.fuzzySet = fuzzySet;
    }

    public String getName() {
        return name;
    }

    public FuzzySet getFuzzySet() {
        return fuzzySet;
    }

    public double computeMembershipValue(double crispValue) {
        return fuzzySet.computeMembershipValue(crispValue);
    }
}
