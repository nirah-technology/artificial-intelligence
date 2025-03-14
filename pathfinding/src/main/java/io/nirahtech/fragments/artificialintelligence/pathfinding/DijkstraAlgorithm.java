package io.nirahtech.fragments.artificialintelligence.pathfinding;

import java.util.List;

public class DijkstraAlgorithm extends Algorithm {
    DijkstraAlgorithm(final Graph graph) {
        super(graph);
    }

    @Override
    protected void run() {
        // Initialisation
        List<Node> nodes = this.graph.getNodes();
        boolean exitFound = false;
        
        // Boucle principale
        while(nodes.size() != 0 && !exitFound) {
            // Recherche du node avec la distance la plus faible
            Node currentNode = nodes.get(0);
            for (Node node : nodes) {
                if (node.distanceFromStart < currentNode.distanceFromStart) {
                    currentNode = node;
                }
            }
            
            if (currentNode.equals(this.graph.getOutputNode())) {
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
