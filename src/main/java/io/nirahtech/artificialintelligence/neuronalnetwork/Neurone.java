package io.nirahtech.artificialintelligence.neuronalnetwork;

import io.nirahtech.artificialintelligence.neuronalnetwork.functions.ActivationFunction;
import io.nirahtech.artificialintelligence.neuronalnetwork.functions.ActivationFunctions;

public final class Neurone {
    private final int inputSize;
    private final double[] weights;
    private final ActivationFunction<?> activationFunction;
    private double lastSum;
    private double output;

    private Neurone(final int inputSize) {
        this.inputSize = inputSize;
        this.output = Double.NaN;
        this.weights = new double[inputSize + 1];
        for (int i = 0; i < weights.length; i++) {
            this.weights[i] = Math.random() * 2.0D - 1.0D;
        }
        this.activationFunction = ActivationFunctions.SIGMOIDE.getFunction();
    }

    public ActivationFunction<?> getActivationFunction() {
        return activationFunction;
    }

    public double[] getWeights() {
        return weights;
    }

    public double getWeight(int index) {
        return this.weights[index];
    }

    public void setWeight(final int index, final double weight) {
        this.weights[index] = weight;
    }

    public double getLastSum() {
        return lastSum;
    }

    public double activate(final double[] inputs) {
        this.lastSum = this.output;
        return this.output;
    }
    
    public void clear() {
        this.output = Double.NaN;
    }


    public static Neurone of(final int inputSize) {
        return new Neurone(inputSize);
    }
}
