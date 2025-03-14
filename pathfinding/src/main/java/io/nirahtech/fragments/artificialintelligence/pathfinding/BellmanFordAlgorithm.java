package io.nirahtech.fragments.artificialintelligence.pathfinding;

import java.util.List;

public class BellmanFordAlgorithm extends Algorithm {
    BellmanFordAlgorithm(final Graph graph) {
        super(graph);
    }

    // Méthode de résolution
    @Override
    protected void run() {
        // Initialisation
        boolean isDistanceChanged = true;
        int i = 0;
        List<Arc> arcs = this.graph.getArcs();
        
        // Boucle principale
        int maxIterations = this.graph.countNodes() - 1;
        while (i < maxIterations && isDistanceChanged) {
            isDistanceChanged = false;
            for (Arc arc : arcs) {
                if (arc.source().distanceFromStart + arc.cost() < arc.target().distanceFromStart) {
                    // On a trouvé un chemin plus court
                    arc.target().distanceFromStart = arc.source().distanceFromStart + arc.cost();
                    arc.target().precursor = arc.source();
                    isDistanceChanged = true;
                }
            }
            i++;
        }
        
        // Test si boucle négative
        for (Arc arc : arcs) {
            if (arc.source().distanceFromStart + arc.cost() < arc.target().distanceFromStart) {
                System.err.println("Boucle négative - pas de chemin le plus court");
            }
        }
    }

}
