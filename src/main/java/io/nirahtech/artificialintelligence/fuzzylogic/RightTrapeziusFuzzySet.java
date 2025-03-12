package io.nirahtech.artificialintelligence.fuzzylogic;

public class RightTrapeziusFuzzySet extends FuzzySet {
    public RightTrapeziusFuzzySet(double min, double max, double endLowShelf, double startHighShelf) {
        super(min, max);
        this.add(min, 0);
        this.add(endLowShelf, 0);
        this.add(startHighShelf, 1);
        this.add(max, 1);
    }
}