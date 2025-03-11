package io.nirahtech.artificialintelligence.neuralnetwork;

import java.util.Objects;

/**
 * Classe abstraite représentant un réseau de neurones générique.
 * <p>
 * Cette classe regroupe les fonctionnalités communes à tous les types de réseaux de neurones. Elle permet la propagation avant
 * (évaluation des entrées), l'entraînement via rétropropagation, ainsi que la gestion des poids et du taux d'apprentissage.
 * </p>
 */
public abstract class AbstractNeuralNetwork implements NeuralNetwork {
    
    /**
     * Couche d'entrée du réseau de neurones.
     */
    protected final NeuralLayer inputLayer;

    /**
     * Couches cachées du réseau de neurones.
     */
    protected final NeuralLayer[] hiddenLayers;

    /**
     * Couche de sortie du réseau de neurones.
     */
    protected final NeuralLayer outputLayer;

    /**
     * Taux d'apprentissage utilisé pour ajuster les poids pendant l'entraînement.
     */
    protected double learningRate;

    /**
     * Indicateur de l'état du modèle (entraîné ou non).
     */
    protected boolean isTrained = false;

    /**
     * Constructeur de la classe {@link AbstractNeuralNetwork}.
     * 
     * @param inputLayer La couche d'entrée du réseau de neurones.
     * @param hiddenLayers Les couches cachées du réseau de neurones.
     * @param outputLayer La couche de sortie du réseau de neurones.
     * @param learningRate Le taux d'apprentissage pour ajuster les poids.
     */
    protected AbstractNeuralNetwork(NeuralLayer inputLayer, NeuralLayer[] hiddenLayers, NeuralLayer outputLayer, double learningRate) {
        Objects.requireNonNull(inputLayer, "La couche d'entrée ne peut être null");
        Objects.requireNonNull(hiddenLayers, "Les couches cachées ne peuvent être null");
        Objects.requireNonNull(outputLayer, "La couche de sortie ne peut être null");
        this.inputLayer = inputLayer;
        this.hiddenLayers = hiddenLayers;
        this.outputLayer = outputLayer;
        this.learningRate = learningRate;
    }

    @Override
    public double[] evaluate(final double[] input) {
        Objects.requireNonNull(input, "L'entrée ne peut être null");
        double[] inputForLayer = input;
        double[] outputForLayer;
        this.clear();

        // Propagation à travers la couche d'entrée
        outputForLayer = this.inputLayer.evaluate(inputForLayer);
        inputForLayer = outputForLayer;

        // Propagation à travers les couches cachées
        for (final NeuralLayer hiddenLayer : this.hiddenLayers) {
            outputForLayer = hiddenLayer.evaluate(inputForLayer);
            inputForLayer = outputForLayer;
        }

        // Propagation à travers la couche de sortie
        outputForLayer = this.outputLayer.evaluate(inputForLayer);

        return outputForLayer;
    }

    @Override
    public void clear() {
        this.inputLayer.clear();
        for (NeuralLayer layer : hiddenLayers) {
            layer.clear();
        }
        this.outputLayer.clear();
    }


    @Override
    public void train(double[][] inputs, double[][] expectedOutputs, int epochs) {
        train(inputs, expectedOutputs, epochs, 0.001);
    }

    @Override
    public void train(double[][] inputs, double[][] expectedOutputs, int epochs, double erreurCible) {
        if (inputs.length != expectedOutputs.length) {
            throw new IllegalArgumentException("Le nombre d'entrées doit correspondre au nombre de sorties attendues");
        }

        for (int epoch = 0; epoch < epochs; epoch++) {
            double erreurTotale = 0.0;

            // Mélanger les données pour éviter un biais
            shuffleData(inputs, expectedOutputs);

            for (int i = 0; i < inputs.length; i++) {
                double[] outputs = this.evaluate(inputs[i]);
                double[] errors = new double[outputs.length];

                for (int j = 0; j < outputs.length; j++) {
                    errors[j] = expectedOutputs[i][j] - outputs[j];
                    erreurTotale += Math.pow(errors[j], 2);
                }

                this.backPropagate(errors);
            }

            erreurTotale = erreurTotale / (2 * inputs.length);

            // Affichage de l'erreur toutes les 100 époques
            if (epoch % 100 == 0) {
                System.out.println("Époque " + epoch + ": Erreur = " + erreurTotale);
            }

            // Vérification si l'erreur cible est atteinte
            if (erreurTotale <= erreurCible) {
                System.out.println("Erreur cible atteinte à l'époque " + epoch + ": " + erreurTotale);
                this.isTrained = true;
                break;
            }
        }
        this.isTrained = true;
    }

    /**
     * Mélange les données d'entrée et les sorties attendues de manière aléatoire.
     * 
     * @param donnees Les données d'entrée à mélanger.
     * @param sortiesAttendues Les sorties attendues à mélanger.
     */
    protected void shuffleData(double[][] donnees, double[][] sortiesAttendues) {
        for (int i = donnees.length - 1; i > 0; i--) {
            int j = (int) (Math.random() * (i + 1));

            // Échanger les données
            double[] tempDonnees = donnees[i];
            donnees[i] = donnees[j];
            donnees[j] = tempDonnees;

            // Échanger les sorties attendues correspondantes
            double[] tempSorties = sortiesAttendues[i];
            sortiesAttendues[i] = sortiesAttendues[j];
            sortiesAttendues[j] = tempSorties;
        }
    }

    /**
     * Ajuste les poids des neurones en fonction du taux d'apprentissage.
     */
    protected void adjustWeights() {
        this.inputLayer.adjustWeights(this.learningRate);

        for (NeuralLayer layer : this.hiddenLayers) {
            layer.adjustWeights(this.learningRate);
        }

        this.outputLayer.adjustWeights(this.learningRate);
    }

    @Override
    public int countLayers() {
        int count = 0;
        if (Objects.nonNull(this.inputLayer)) {
            count++;
        }
        if (Objects.nonNull(this.hiddenLayers)) {
            count += this.hiddenLayers.length;
        }
        if (Objects.nonNull(this.outputLayer)) {
            count++;
        }
        return count;
    }

    @Override
    public boolean isTrained() {
        return this.isTrained;
    }

    @Override
    public void setLearningRate(double learningRate) {
        this.learningRate = learningRate;
    }

    @Override
    public double getLearningRate() {
        return this.learningRate;
    }
}
