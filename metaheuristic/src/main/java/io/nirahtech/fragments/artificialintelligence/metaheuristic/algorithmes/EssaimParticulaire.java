package io.nirahtech.fragments.artificialintelligence.metaheuristic.algorithmes;

import java.util.ArrayList;

import io.nirahtech.fragments.artificialintelligence.metaheuristic.Algorithm;
import io.nirahtech.fragments.artificialintelligence.metaheuristic.Problem;
import io.nirahtech.fragments.artificialintelligence.metaheuristic.Solution;
import io.nirahtech.fragments.artificialintelligence.metaheuristic.UserInterface;

// Algorithme par essaim : plusieurs solutions vont se déplacer dans l'espace de recherche
public abstract class EssaimParticulaire extends Algorithm {
    protected ArrayList<Solution> solutions;
    protected Solution meilleureSolution;
    protected Solution meilleureActuelle;

    protected final static int NB_INDIVIDUS = 30;
    
    @Override
    public final void resolve(Problem problem, UserInterface userInterface) {
        super.resolve(problem, userInterface);
        solutions = new ArrayList<>();
        for (int i = 0; i < NB_INDIVIDUS; i++) {
            Solution nouvelleSol = problem.generateRandomSolution();
            solutions.add(nouvelleSol);
        }
        meilleureSolution = problem.getBestSolution(solutions);
        meilleureActuelle = meilleureSolution;
        
        // Boucle
        while (!mustStop()) {
            updateVariables();
            updateSolutions();
            increment();
        }
        
        sendResult();
    }
    
    protected abstract void updateVariables();
    protected abstract void updateSolutions();
    protected abstract boolean mustStop();
    protected abstract void increment();
}
