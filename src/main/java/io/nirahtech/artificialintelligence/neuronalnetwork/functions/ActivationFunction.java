package io.nirahtech.artificialintelligence.neuronalnetwork.functions;

import java.io.Serializable;

public interface ActivationFunction extends Serializable {
    double apply(final double x);
    double derivate(final double x);
}
