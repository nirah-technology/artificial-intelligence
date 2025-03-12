package io.nirahtech.artificialintelligence.fuzzylogic;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LinguisticVariable {
    private final String name;
    private final List<LinguisticValue> linguisticValues;
    private final double min;
    private final double max;

    public LinguisticVariable(String name, double min, double max) {
        this.name = name;
        this.min = min;
        this.max = max;
        this.linguisticValues = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public double getMin() {
        return min;
    }

    public double getMax() {
        return max;
    }

    public void add(String name, FuzzySet fuzzySet) {
        linguisticValues.add(new LinguisticValue(name, fuzzySet));
    }

    public void add(LinguisticValue linguisticValue) {
        linguisticValues.add(linguisticValue);
    }

    public List<LinguisticValue> getLinguisticValues() {
        return linguisticValues;
    }

    public void clear() {
        linguisticValues.clear();
    }

    public Optional<LinguisticValue> findLinguisticValue(String name) {
        return linguisticValues.stream().filter(value -> value.getName().equalsIgnoreCase(name)).findFirst();
    }
}
