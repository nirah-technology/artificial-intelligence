package io.nirahtech.fragments.artificialintelligence.pathfinding;

import java.util.List;

public interface Graph {
    Node getStartingNode();
    Node getOutputNode();

    List<Node> getNodes();
    List<Node> getNeightbourgNodes(Node source);
    List<Arc> getArcs();
    List<Arc> getOutgoingArcs(Node source);

    int countNodes();
    double cost(Node start, Node arrival);
    String rebuildPath();
    double computeEstimatedDistance();
    void clear();
}
