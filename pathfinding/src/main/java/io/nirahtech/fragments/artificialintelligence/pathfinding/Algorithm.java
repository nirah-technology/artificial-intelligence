package io.nirahtech.fragments.artificialintelligence.pathfinding;

public abstract class Algorithm {
    protected final Graph graph;
    protected Algorithm(final Graph graph) {
        this.graph = graph;
    }

    public final Graph getGraph() {
        return this.graph;
    }

    protected abstract void run();

    public final void resolve() {
        this.graph.clear();
        this.run();
    }
}
