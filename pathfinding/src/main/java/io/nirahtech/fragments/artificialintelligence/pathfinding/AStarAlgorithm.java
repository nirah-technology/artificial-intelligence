package io.nirahtech.fragments.artificialintelligence.pathfinding;

import java.util.List;

public class AStarAlgorithm extends Algorithm {
    AStarAlgorithm(final Graph graph) {
        super(graph);
    }

    @Override
    protected void run() {
        // Initialisation
        this.graph.computeEstimatedDistance();
        List<Node> nodes = this.graph.getNodes();
        boolean exitFound = false;
        
        // Boucle principale
        while(!nodes.isEmpty() && !exitFound) {
            // Recherche du node avec la distance la plus faible
            Node currentNode = nodes.get(0);
            for (Node node : nodes) {
                if (node.distanceFromStart + node.estimatedDistance < currentNode.distanceFromStart + currentNode.estimatedDistance) {
                    currentNode = node;
                }
            }
            
            if (currentNode.equals(this.graph.getOutputNode())) {
                // On a trouvé la sortie
                exitFound = true;
            }
            else {
                // On applique les arcs sortants de ce node
                List<Arc> outgoingArcs = this.graph.getOutgoingArcs(currentNode);
                
                for (Arc arc : outgoingArcs) {
                    if (arc.source().distanceFromStart + arc.cost() < arc.target().distanceFromStart) {
                        arc.target().distanceFromStart = arc.source().distanceFromStart + arc.cost();
                        arc.target().precursor = arc.source();
                    }
                }
                
                nodes.remove(currentNode);
            }
        }
    }
}
