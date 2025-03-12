package io.nirahtech.artificialintelligence.fuzzylogic;

public class TriangleFuzzySet extends FuzzySet {
    public TriangleFuzzySet(double min, double max, double startOfTheBase, double vertex, double endOfTheBase) {
        super(min, max);
        this.add(min, 0);
        this.add(startOfTheBase, 0);
        this.add(vertex, 1);
        this.add(endOfTheBase, 0);
        this.add(max, 0);
    }
}