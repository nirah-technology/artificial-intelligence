package io.nirahtech.fragments.artificialintelligence.genetic;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public abstract class Entity<G extends Gene> implements Feedback, Mutant {
    protected final List<G> genes;
    protected double fitness;

    protected Entity() {
        this.genes = new ArrayList<>();
    }

    protected final void lostGene(G gene) {
        if (this.genes.contains(gene)) {
            this.genes.remove(gene);
        }
    }

    protected final void addGene(G gene) {
        if (!this.genes.contains(gene)) {
            this.genes.add(gene);
        }
    }

    protected abstract void changeGene(G gene);

    public final double getFitness() {
        return this.fitness;
    }

@Override
    public String toString() {
        String gen = "(" + fitness + ")";
        StringJoiner sj = new StringJoiner(" - ");
        sj.add(gen);
        for(Gene gene : this.genes) {
            sj.add(gene.toString());
        }
        return sj.toString();
    }

}
