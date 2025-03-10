package io.nirahtech.artificialintelligence.neuronalnetwork.functions;

public interface ActivationFunction<T> {
    double apply(final T x);
    double derivate(final T x);
}
