package io.nirahtech.fragments.artificialintelligence.genetic;

import java.util.List;

public interface Problem<G extends Gene, E extends Entity<G>> {
    E createEntity();

    E createEntityUsing2Parents(E parent1, E parent2);

    E createEntityUsingSingleParent(E parent);

    void evaluate(List<E> population);
}
