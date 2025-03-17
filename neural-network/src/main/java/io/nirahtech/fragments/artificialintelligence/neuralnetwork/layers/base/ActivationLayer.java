package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base;

import java.util.Optional;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.ActivationFunction;

public interface ActivationLayer {
    Optional<ActivationFunction> getActivationFunction();
}
