package io.nirahtech.fragments.artificialintelligence.genetic;

public interface Gene {

    /**
     * Mutation (suppression, ajout ou modification de gènes)
     */
    void mutate();

    /**
     * Creates a new gene by crossing over with another gene.
     *
     * @param other The other gene to crossover with.
     * @return A new gene created by crossing over with the other gene.
     */
    Gene crossoverWith(Gene other);
}
