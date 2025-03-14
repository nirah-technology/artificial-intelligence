package io.nirahtech.fragments.artificialintelligence.metaheuristic;

import java.util.List;

// Un problème générique
public interface Problem {
    // Renvoie le voisinage d'une solution
    List<Solution> getNeighborhood(Solution currentSolution);
    
    // Créé une solution aléatoire
    Solution generateRandomSolution();
    
    // Renvoie la meilleure solution d'un ensemble
    Solution getBestSolution(List<Solution> solutions);
}
