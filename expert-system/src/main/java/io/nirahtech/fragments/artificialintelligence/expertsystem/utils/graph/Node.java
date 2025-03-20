package io.nirahtech.fragments.artificialintelligence.expertsystem.utils.graph;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public final class Node<T> {
    private final T value;
    private Node<T> parentNode;
    private final Set<Node<T>> children;
    

    Node(final T value) {
        Objects.requireNonNull(value);
        this.value = value;
        this.children = new HashSet<>();
    }

    void addChild(final Node<T> child) {
        Objects.requireNonNull(child);
        this.children.add(child);
        child.setParentNode(this);
    }

    public Set<Node<T>> getChildren() {
        return children;
    }

    private void setParentNode(final Node<T> parentNode) {
        Objects.requireNonNull(parentNode);
        this.parentNode = parentNode;
    }

    public Node<T> getParentNode() {
        return parentNode;
    }

    public T getValue() {
        return value;
    }
    
    public String toString(String prefix) {
        StringBuilder sb = new StringBuilder();
        sb.append(prefix).append("└── ").append(value.toString()).append("\n");
        
        String childPrefix = prefix + "    ";
        int childCount = 0;
        for (Node<T> child : children) {
            childCount++;
            if (childCount == children.size()) {
                childPrefix = prefix + "    ";
            } else {
                childPrefix = prefix + "│   ";
            }
            sb.append(child.toString(childPrefix));
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return toString("");
    }
}
