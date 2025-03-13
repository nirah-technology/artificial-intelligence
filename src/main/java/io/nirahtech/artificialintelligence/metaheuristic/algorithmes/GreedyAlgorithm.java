package io.nirahtech.artificialintelligence.metaheuristic.algorithmes;

import io.nirahtech.artificialintelligence.metaheuristic.Algorithm;
import io.nirahtech.artificialintelligence.metaheuristic.Problem;
import io.nirahtech.artificialintelligence.metaheuristic.UserInterface;

// Résolution par algorithme glouton : construction progressive de la solution
public abstract class GreedyAlgorithm extends Algorithm {
    @Override
    public final void resolve(Problem problem, UserInterface userInterface) {
        super.resolve(problem, userInterface);
        buildSolution();
        sendResult();
    }
    
    protected abstract void buildSolution();
}
