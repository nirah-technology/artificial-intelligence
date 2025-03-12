package io.nirahtech.artificialintelligence.fuzzylogic;

public class TrapeziusFuzzySet extends FuzzySet {

    public TrapeziusFuzzySet(double min, double max, double startOfBase, double startOfShelf, double endOfShelf, double endOfBase) {
        super(min, max);
        this.add(min, 0);
        this.add(startOfBase, 0);
        this.add(startOfShelf, 1);
        this.add(endOfShelf, 1);
        this.add(endOfBase, 0);
        this.add(max, 0);
    }
    
}