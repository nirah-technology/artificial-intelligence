package Metaheuristique.Algorithmes;

import Metaheuristique.Algorithme;
import Metaheuristique.IHM;
import Metaheuristique.IProbleme;

// Résolution par algorithme glouton : construction progressive de la solution
public abstract class AlgorithmeGlouton extends Algorithme {
    @Override
    public final void Resoudre(IProbleme pb, IHM ihm) {
        super.Resoudre(pb, ihm);
        ConstruireSolution();
        EnvoyerResultat();
    }
    
    protected abstract void ConstruireSolution();
}
