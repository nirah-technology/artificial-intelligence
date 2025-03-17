package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.ComputationalNeuron;

public interface NeuralLayer extends Layer {
    ComputationalNeuron[] getNeurons();
}
