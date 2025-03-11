package io.nirahtech.artificialintelligence.neuronalnetwork;

import java.io.Serializable;

import io.nirahtech.artificialintelligence.neuronalnetwork.functions.ActivationFunction;
import io.nirahtech.artificialintelligence.neuronalnetwork.functions.ActivationFunctions;

public final class Neurone implements Serializable {
    private final int inputSize;
    private final double[] weights;
    private final ActivationFunction activationFunction;
    private double lastSum;
    private double output;
    private double delta;
    private double[] lastInputs;

    private Neurone(final int inputSize, final ActivationFunction activationFunction) {
        this.inputSize = inputSize;
        this.output = Double.NaN;
        this.weights = new double[inputSize + 1]; // +1 pour le biais
        for (int i = 0; i < weights.length; i++) {
            this.weights[i] = Math.random() * 2.0D - 1.0D;
        }
        this.activationFunction = activationFunction;
        this.lastInputs = new double[inputSize];
    }

    private Neurone(final int inputSize) {
        this(inputSize, ActivationFunctions.SIGMOIDE.getFunction());
    }

    public ActivationFunction getActivationFunction() {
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

    public double getOutput() {
        return output;
    }

    public double getDelta() {
        return delta;
    }

    public void setDelta(double delta) {
        this.delta = delta;
    }

    public double[] getLastInputs() {
        return lastInputs;
    }

    public double activate(final double[] inputs) {
        if (inputs.length != this.inputSize) {
            throw new IllegalArgumentException("Le nombre d'entrées doit correspondre à la taille d'entrée du neurone");
        }
        
        // Sauvegarde des entrées pour l'apprentissage
        System.arraycopy(inputs, 0, this.lastInputs, 0, inputs.length);
        
        // Calcul de la somme pondérée
        double sum = this.weights[0]; // Le poids à l'index 0 est le biais
        for (int i = 0; i < inputs.length; i++) {
            sum += inputs[i] * this.weights[i + 1];
        }
        
        this.lastSum = sum;
        this.output = this.activationFunction.apply(sum);
        
        return this.output;
    }
    
    public void calculerDelta(double erreur) {
        this.delta = erreur * this.activationFunction.derivate(this.lastSum);
    }
    
    public void adjustWeights(double tauxApprentissage) {
        // Ajuster le biais (weights[0])
        this.weights[0] += tauxApprentissage * this.delta;
        
        // Ajuster les autres poids
        for (int i = 0; i < this.inputSize; i++) {
            this.weights[i + 1] += tauxApprentissage * this.delta * this.lastInputs[i];
        }
    }
    
    public void clear() {
        this.output = Double.NaN;
        this.lastSum = 0;
        this.delta = 0;
    }

    public static Neurone of(final int inputSize) {
        return new Neurone(inputSize);
    }
    
    public static Neurone of(final int inputSize, final ActivationFunction activationFunction) {
        return new Neurone(inputSize, activationFunction);
    }
}
