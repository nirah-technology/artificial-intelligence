package io.nirahtech.fragments.artificialintelligence.expertsystem.utils.graph;

import java.util.HashSet;
import java.util.Set;

public final class Graph<T> {
    private final Set<Node<T>> nodes;

    Graph() {
        this.nodes = new HashSet<>();
    }

    /**
     * @return the nodes
     */
    public Set<Node<T>> getNodes() {
        return nodes;
    }

    void addNode(Node<T> node) {
        nodes.add(node);
    }

    void removeNode(Node<T> node) {
        nodes.remove(node);
    }

    boolean hasNode(Node<T> node) {
        return nodes.contains(node);
    }

    private int countNodeDepth(Node<T> node) {
        int depth = 1;
        if (!node.getChildren().isEmpty()) {
            int childDepth = 0;
            int max = childDepth;
            for (Node<T> child : node.getChildren()) {
                childDepth = countNodeDepth(child);
                if (childDepth > max) {
                    max = childDepth;
                }
            }
            depth += max;
        }
        return depth;
    }

    public int countMaxDepth() {
        int maxDepth = 0;
        for (Node<T> node : nodes) {
            int depth = countNodeDepth(node);
            if (depth > maxDepth) {
                maxDepth = depth;
            }
        }
        return maxDepth;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (nodes.isEmpty()) {
            sb.append("Empty Graph");
        } else {
            for (Node<T> node : nodes) {
                sb.append(node.toString(""));
            }
        }
        return sb.toString();
    }
}
