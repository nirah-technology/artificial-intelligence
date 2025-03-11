package io.nirahtech.artificialintelligence.neuronalnetwork;

import java.io.Serializable;

public interface NeuronalNetwork extends Trainer, Serializable {
    double[] evaluate(final double[] input);
    void clear();
    int predict(double[] inputs);
    int countLayers();
    double[] backPropagate(double[] gradients);

}
