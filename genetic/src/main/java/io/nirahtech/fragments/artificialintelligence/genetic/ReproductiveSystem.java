package io.nirahtech.fragments.artificialintelligence.genetic;

import java.util.List;

/**
 * Class used to manage entity creation.
 * @param <G> The type of gene used in the solution.
 * @param <E> The type of entity representing a solution.
 */
class ReproductiveSystem<G extends Gene, E extends Entity<G>> {

    private final Problem<G, E> problem;
    private final Settings settings;

    ReproductiveSystem(Problem<G, E> problem, Settings settings) {
        this.problem = problem;
        this.settings = settings;
    }

    public E createEntity() {
        return problem.createEntity();
    }

    public E createEntityUsingParents(E parent1, E parent2) {
        if (this.settings.random.nextDouble() < this.settings.crossoverRate) {
            return problem.createEntityUsing2Parents(parent1, parent2);
        }
        return this.createEntityUsingSingleParent(parent1);
    }

    public E createEntityUsingSingleParent(E parent) {
        return problem.createEntityUsingSingleParent(parent);
    }

    public List<E> createEntities(int number) {
        List<E> entities = new java.util.ArrayList<>();
        for(int index = 0; index < number; index++){
            entities.add(createEntity());
        }
        return entities;
    }
}
