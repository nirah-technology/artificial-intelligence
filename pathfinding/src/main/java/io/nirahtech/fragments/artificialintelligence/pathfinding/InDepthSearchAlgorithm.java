package io.nirahtech.fragments.artificialintelligence.pathfinding;

import java.util.List;
import java.util.Stack;

public final class InDepthSearchAlgorithm extends Algorithm {
    InDepthSearchAlgorithm(final Graph graph) {
        super(graph);
    }

    @Override
    protected void run() {
        // Création de la liste des noeuds non visités et de la pile
        List<Node> nonVisitedNodes = this.graph.getNodes();
        Stack<Node> nodesToVisit = new Stack<>();
        nodesToVisit.push(this.graph.getStartingNode());
        nonVisitedNodes.remove(this.graph.getStartingNode());
        
        // Initialisation de la sortie
        Node outputNode = this.graph.getOutputNode();
        boolean exitFound = false;
        
        // Boucle principale
        while(!exitFound && nodesToVisit.size() != 0) {
            Node currentNode = nodesToVisit.pop();
            if (currentNode.equals(outputNode)) {
                // On a fini l'algorithme
                exitFound = true;
            }
            else {
                // On ajoute les voisins non encore visités
                for (Node node : this.graph.getNeightbourgNodes(currentNode)) {
                    if (nonVisitedNodes.contains(node)) {
                        nonVisitedNodes.remove(node);
                        node.precursor = currentNode;
                        node.distanceFromStart = currentNode.distanceFromStart + this.graph.cost(currentNode, node);
                        nodesToVisit.push(node);
                    }
                }
            }
        }
    }

}
