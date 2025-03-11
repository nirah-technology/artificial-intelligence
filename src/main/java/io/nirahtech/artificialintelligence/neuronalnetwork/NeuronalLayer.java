package io.nirahtech.artificialintelligence.neuronalnetwork;

import java.io.Serializable;
import java.util.Objects;

import io.nirahtech.artificialintelligence.neuronalnetwork.functions.ActivationFunction;

public class NeuronalLayer implements Serializable {
    private final Neurone[] neurones;
    private final int inputSizePerNeurone;
    private final int totalNeuronesInLayer;
    private final ActivationFunction activationFunction;
    private double[] outputs;

    public NeuronalLayer(final int inputSizePerNeurone, final int totalNeuronesInLayer, final ActivationFunction function) {
        Objects.requireNonNull(function);
        this.inputSizePerNeurone = inputSizePerNeurone;
        this.totalNeuronesInLayer = totalNeuronesInLayer;
        this.activationFunction = function;
        this.neurones = new Neurone[totalNeuronesInLayer];
        this.outputs = new double[totalNeuronesInLayer];
        
        for (int i = 0; i < neurones.length; i++) {
            final Neurone neurone = Neurone.of(inputSizePerNeurone, function);
            neurones[i] = neurone;
        }
    }

    public Neurone[] getNeurones() {
        return neurones;
    }

    public Neurone getNeurone(final int index) {
        return this.neurones[index];
    }
    
    public int getInputSize() {
        return inputSizePerNeurone;
    }
    
    public int getOutputSize() {
        return totalNeuronesInLayer;
    }
    
    public ActivationFunction getActivationFunction() {
        return activationFunction;
    }

    public double[] evaluate(final double[] inputs) {
        for (int i = 0; i < this.neurones.length; i++) {
            outputs[i] = this.neurones[i].activate(inputs);
        }
        return outputs;
    }
    
    public void calculerDeltas(double[] erreurs) {
        for (int i = 0; i < this.neurones.length; i++) {
            this.neurones[i].calculerDelta(erreurs[i]);
        }
    }
    
    public void adjustWeights(double tauxApprentissage) {
        for (Neurone neurone : neurones) {
            neurone.adjustWeights(tauxApprentissage);
        }
    }
    
    public double[] getOutputs() {
        return this.outputs;
    }

    public void clear() {
        for (Neurone neurone : neurones) {
            neurone.clear();
        }
    }

    public static final NeuronalLayer of(final int inputSizePerNeurone, final int totalNeurones, final ActivationFunction function) {
        return new NeuronalLayer(inputSizePerNeurone, totalNeurones, function);
    }
}
