package io.nirahtech.fragments.artificialintelligence.metaheuristic.algorithmes;

import java.util.List;

import io.nirahtech.fragments.artificialintelligence.metaheuristic.Algorithm;
import io.nirahtech.fragments.artificialintelligence.metaheuristic.Problem;
import io.nirahtech.fragments.artificialintelligence.metaheuristic.Solution;
import io.nirahtech.fragments.artificialintelligence.metaheuristic.UserInterface;

// Algorithme du recuit : on va faire des bonds de plus en plus petits avec la température qui baisse
public abstract class AnnealingSimulatesAlgorithm extends Algorithm {
    protected Solution solutionCourante;
    protected Solution meilleureSolution;
    protected double temperature;
    
    @Override
    public final void resolve(Problem problem, UserInterface userInterface) {
        super.resolve(problem, userInterface);
        
        solutionCourante = problem.generateRandomSolution();
        meilleureSolution = solutionCourante;
        initializeTemperature();
        
        while (!mustStop()) {
            List<Solution> neighborhood = problem.getNeighborhood(solutionCourante);
            if (neighborhood != null) {
                Solution meilleurVoisin = problem.getBestSolution(neighborhood);
                update(meilleurVoisin);
            }
            increment();
            updateTemperature();
        }
        sendResult();
    }
    
    protected abstract void updateTemperature();
    protected abstract void initializeTemperature();
    protected abstract boolean mustStop();
    protected abstract void update(Solution solution);
    protected abstract void increment();
}
