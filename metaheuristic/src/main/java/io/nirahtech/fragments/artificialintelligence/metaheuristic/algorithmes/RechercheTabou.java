package io.nirahtech.fragments.artificialintelligence.metaheuristic.algorithmes;

import java.util.List;

import io.nirahtech.fragments.artificialintelligence.metaheuristic.Algorithm;
import io.nirahtech.fragments.artificialintelligence.metaheuristic.Problem;
import io.nirahtech.fragments.artificialintelligence.metaheuristic.Solution;
import io.nirahtech.fragments.artificialintelligence.metaheuristic.UserInterface;

// Recherche tabou : on se déplace sur le meilleur voisin non présent dans la liste taboue
public abstract class RechercheTabou extends Algorithm {
    protected Solution solutionCourante;
    protected Solution meilleureSolution;
    
    @Override
    public final void resolve(Problem problem, UserInterface userInterface) {
        super.resolve(problem, userInterface);
        
        solutionCourante = problem.generateRandomSolution();
        meilleureSolution = solutionCourante;
        AjouterListeTaboue(solutionCourante);
        
        while (!mustStop()) {
            List<Solution> voisinage = problem.getNeighborhood(solutionCourante);
            if (voisinage != null) {
                voisinage = EnleverSolutionsTaboues(voisinage);
                Solution meilleurVoisin = problem.getBestSolution(voisinage);
                if (meilleurVoisin != null) {
                    update(meilleurVoisin);
                }
            }
            increment();
        }
        sendResult();
    }
    
    protected abstract void AjouterListeTaboue(Solution solution);
    protected abstract List<Solution> EnleverSolutionsTaboues(List<Solution> voisinage);
    protected abstract boolean mustStop();
    protected abstract void update(Solution solution);
    protected abstract void increment();
}
