package io.nirahtech.artificialintelligence.metaheuristic.algorithmes;

import java.util.List;

import io.nirahtech.artificialintelligence.metaheuristic.Algorithm;
import io.nirahtech.artificialintelligence.metaheuristic.Problem;
import io.nirahtech.artificialintelligence.metaheuristic.Solution;
import io.nirahtech.artificialintelligence.metaheuristic.UserInterface;

// Descente de gradient : on cherche le meilleur voisin jusqu'à ce qu'il n'y ait plus d'améliorations
public abstract class DescenteGradient extends Algorithm {
    protected Solution solutionCourante;
    
    @Override
    public final void resolve(Problem problem, UserInterface userInterface) {
        super.resolve(problem, userInterface);
        
        solutionCourante = problem.generateRandomSolution();
        while(!mustStop()) {
            List<Solution> voisinage = problem.getNeighborhood(solutionCourante);
            if (voisinage != null) {
                Solution meilleureSolution = problem.getBestSolution(voisinage);
                update(meilleureSolution);
            }
            increment();
        }
        sendResult();
    }
    
    protected abstract boolean mustStop();
    protected abstract void update(Solution solution);
    protected abstract void increment();
}
