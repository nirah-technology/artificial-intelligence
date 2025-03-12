package io.nirahtech.artificialintelligence.fuzzylogic;

public class LeftTrapeziusFuzzySet extends FuzzySet {
    public LeftTrapeziusFuzzySet(double min, double max, double endHighShelf, double startLowShelf) {
        super(min, max);
        this.add(min, 1);
        this.add(endHighShelf, 1);
        this.add(startLowShelf, 0);
        this.add(max, 0);
    }
}