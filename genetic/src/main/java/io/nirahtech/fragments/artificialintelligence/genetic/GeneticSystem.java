package io.nirahtech.fragments.artificialintelligence.genetic;

import java.util.ArrayList;
import java.util.List;

public class GeneticSystem<G extends Gene, E extends Entity<G>> {
    private final List<E> population;
    private int iteration = 0;
    private double bestFitness;
    private final Problem<G, E> problem;
    private final Settings settings;

    private final ReproductiveSystem<G, E> reproductiveSystem;

    public GeneticSystem(final Problem<G, E> problem, final Settings settings) {
        this.problem = problem;
        this.population = new ArrayList<>();
        this.reproductiveSystem = new ReproductiveSystem<>(problem, settings);
        this.settings = new Settings();
        
    }

    public Settings getSettings() {
        return this.settings;
    }

    private void survive(List<E> newGeneration) {
        this.population.clear();
        this.population.addAll(newGeneration);
    }

    private E select() {
        int index1 = this.settings.random.nextInt(this.settings.totalEntities);
        int index2 = this.settings.random.nextInt(this.settings.totalEntities);
        if (this.population.get(index1).fitness <= this.population.get(index2).fitness) {
            return this.population.get(index1);
        }
        else {
            return this.population.get(index2);
        }
    }

    public E run() {
        this.population.addAll(this.reproductiveSystem.createEntities(settings.totalEntities));
        this.problem.evaluate(this.population);

        this.bestFitness = this.settings.minFitness + 1;
        E best = null;
        while(this.iteration < this.settings.maxGenerations && this.bestFitness > this.settings.minFitness) {
            best = this.evaluateAndGetBestEntity(this.population);
            this.bestFitness = best.fitness;
            List<E> newPopulation = this.reproduce(best);
            survive(newPopulation);
            this.iteration++;
        }
        return best;
    }

    private E evaluateAndGetBestEntity(List<E> population) {
        E best = this.population.get(0);
        for(E entity : population) {
            best.evaluate();
            if (entity.fitness < best.fitness) {
                best = entity;
            }
        }
        return best;
    }

    private List<E> reproduce(E best) {
        List<E> newPopulation = new ArrayList<>();
        newPopulation.add(best); // élitisme
        for (int i = 0; i < this.settings.totalEntities - 1; i++) {
            // Avec ou sans crossover ?
            if (this.settings.random.nextDouble() < this.settings.crossoverRate) {
                // Avec crossover, donc deux parents
                E parent1 = this.select();
                E parent2 = this.select();
                // Reproduction
                newPopulation.add(this.reproductiveSystem.createEntityUsingParents(parent1, parent2));
            }
            else {
                // Sans crossover, un seul parent
                E parent = this.select();
                // Reproduction
                newPopulation.add(this.reproductiveSystem.createEntityUsingSingleParent(parent));
            }
        }
        return newPopulation;
    }

    private List<E> reproduceV2(E best) {
        List<E> newPopulation = new ArrayList();
        newPopulation.add(best); // élitisme
        for (int i = 0; i < this.settings.totalEntities - 1; i++) {
            // Avec ou sans crossover ?
            newPopulation.add(this.reproductiveSystem.createEntityUsingParents(this.select(), this.select()));
        }
        return newPopulation;
    }

}
