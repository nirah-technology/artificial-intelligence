package io.nirahtech.fragments.artificialintelligence.pathfinding;

public abstract class Node {
    protected Node precursor = null;
    protected double distanceFromStart = Double.POSITIVE_INFINITY;
    protected double estimatedDistance;


}
