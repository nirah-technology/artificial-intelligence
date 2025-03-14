package io.nirahtech.fragments.artificialintelligence.neuralnetwork;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import java.util.logging.Logger;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.ActivationFunction;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.ActivationFunctions;

public final class Neurone implements Serializable {
    private static final Logger LOGGER = Logger.getLogger(Neurone.class.getName());
    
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

    public Optional<ActivationFunction> getActivationFunction() {
        return Optional.ofNullable(activationFunction);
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
        Objects.requireNonNull(inputs);
        if (inputs.length != this.inputSize) {
            LOGGER.severe("Le nombre d'entrées doit correspondre à la taille d'entrée du neurone." + this.inputSize);
            LOGGER.severe("Nombre d'entrées du neuronne: " + this.inputSize);
            LOGGER.severe("Taille de la donnée d'entrée: " + inputs.length);
            throw new IllegalArgumentException("Le nombre d'entrées doit correspondre à la taille d'entrée du neurone.");
        }
        
        // Sauvegarde des entrées pour l'apprentissage
        System.arraycopy(inputs, 0, this.lastInputs, 0, inputs.length);
        
        // Calcul de la somme pondérée
        double sum = this.weights[0]; // Le poids à l'index 0 est le biais
        for (int i = 0; i < inputs.length; i++) {
            sum += inputs[i] * this.weights[i + 1];
        }
        
        this.lastSum = sum;
        if (Objects.nonNull(this.activationFunction))  {
            this.output = this.activationFunction.apply(sum);
        } else {
            this.output = sum;
        }
        
        return this.output;
    }
    
    public void calculerDelta(double erreur) {
        if (Objects.nonNull(this.activationFunction)) {
            // Si la fonction d'activation est présente, on utilise sa dérivée
            this.delta = erreur * this.activationFunction.derivate(this.lastSum);
        } else {
            // Si pas de fonction d'activation, pas de non-linéarité, donc delta = erreur
            this.delta = erreur;
        }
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
