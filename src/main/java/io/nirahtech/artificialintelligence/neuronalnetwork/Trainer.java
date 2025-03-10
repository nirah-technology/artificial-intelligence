package io.nirahtech.artificialintelligence.neuronalnetwork;

public interface Trainer {
    void train(double[][] inputs, double[][] expectedOutputs, int epochs);
}
