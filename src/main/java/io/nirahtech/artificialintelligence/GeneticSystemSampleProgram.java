package io.nirahtech.artificialintelligence;

import io.nirahtech.artificialintelligence.genetic.Entity;
import io.nirahtech.artificialintelligence.genetic.GeneticSystem;
import io.nirahtech.artificialintelligence.genetic.Problem;
import io.nirahtech.artificialintelligence.genetic.Settings;

public class GeneticSystemSampleProgram {
    public static void main(String[] args) {
        // Settings
        Settings settings = new Settings();
        settings.totalEntities = 10;
        settings.totalGenesForAnEntity = 10;
        settings.maxGenerations = 100;
        settings.minFitness = 0.0;
        settings.mutationRate = 0.1;
        settings.addGeneRate = 0.2;
        settings.lostGeneRate = 0.1;
        settings.crossoverRate = 0.8;

        // Problem
        // Problem<StringGene, StringEntity> problem = new StringMatchingProblem(settings);
        
        // Genetic system
        // GeneticSystem<StringGene, StringEntity> geneticSystem = new GeneticSystem<>(problem, settings);
        
        // Entity<?> best = geneticSystem.run();
        
        // System.out.println(best);
    }
}
