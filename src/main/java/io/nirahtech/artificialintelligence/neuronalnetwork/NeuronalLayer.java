package io.nirahtech.artificialintelligence.neuronalnetwork;

import java.util.Objects;

import io.nirahtech.artificialintelligence.neuronalnetwork.functions.ActivationFunction;

public class NeuronalLayer {
    private final Neurone[] neurones;

    private NeuronalLayer(final int inputSizePerNeurone, final int totalNeuronesInLayer, final ActivationFunction<?> function) {
        Objects.requireNonNull(inputSizePerNeurone);
        Objects.requireNonNull(totalNeuronesInLayer);
        Objects.requireNonNull(function);
        this.neurones = new Neurone[totalNeuronesInLayer];
        for (int i = 0; i < neurones.length; i++) {
            final Neurone neurone = Neurone.of(inputSizePerNeurone);
            neurones[i] = neurone;
        }
    }

    public Neurone[] getNeurones() {
        return neurones;
    }

    public Neurone getNeurone(final int index) {
        return this.neurones[index];
    }

    public double[] evaluate(final double[] inputs) {
        final double[] outputs = new double[this.neurones.length];
        for (int i = 0; i < this.neurones.length; i++) {
            outputs[i] = this.neurones[i].activate(inputs);
        }
        return outputs;
    }

    public void clear() {
        for (Neurone neurone : neurones) {
            neurone.clear();
        }
    }

    public static final NeuronalLayer of(final int inputSizePerNeurone, final int totalNeurones, final ActivationFunction<?> function) {
        return new NeuronalLayer(inputSizePerNeurone, totalNeurones, function);
    }

}
