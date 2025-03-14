package io.nirahtech.fragments.artificialintelligence.neuralnetwork;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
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

    @Override
    public int countNeurones() {
        int count = 0;
        if (Objects.nonNull(this.inputLayer)) {
            count += this.inputLayer.countNeurones();
        }
        if (Objects.nonNull(this.hiddenLayers)) {
            for (NeuralLayer layer : this.hiddenLayers) {
                count += layer.countNeurones();
            }
        }
        if (Objects.nonNull(this.outputLayer)) {
            count += this.outputLayer.countNeurones();
        }
        return count;
    }

    @Override
    public int countWeights() {
        int count = 0;
        if (Objects.nonNull(this.inputLayer)) {
            count += this.inputLayer.countWeights();
        }
        if (Objects.nonNull(this.hiddenLayers)) {
            for (NeuralLayer layer : this.hiddenLayers) {
                count += layer.countWeights();
            }
        }
        if (Objects.nonNull(this.outputLayer)) {
            count += this.outputLayer.countWeights();
        }
        return count;
    }

    @Override
    public double[] getWeights() {
        // Extraire les poids de chaque couche du réseau
        List<Double> weightsList = new ArrayList<>();

        // Extraire les poids de la couche d'entrée
        for (NeuralLayer layer : this.hiddenLayers) {
            for (int i = 0; i < layer.getWeights().length; i++) {
                weightsList.add(layer.getWeights()[i]);
            }
        }

        for (int i = 0; i < this.outputLayer.getWeights().length; i++) {
            weightsList.add(this.outputLayer.getWeights()[i]);
        }

        // Convertir la liste de poids en tableau
        return weightsList.stream().mapToDouble(Double::doubleValue).toArray();
    }

    @Override
    public final Collection<NeuralLayer> getAllLayers() {
        final List<NeuralLayer> layers = new ArrayList<>();
        if (Objects.nonNull(this.inputLayer)) {
            layers.add(this.inputLayer);
        }
        if (Objects.nonNull(this.hiddenLayers)) {
            layers.addAll(Arrays.asList(this.hiddenLayers));
        }
        if (Objects.nonNull(this.outputLayer)) {
            layers.add(this.outputLayer);
        }
        return Collections.unmodifiableCollection(layers);
    }

    @Override
    public long countParameters() {
        long total = 0L;
        for (NeuralLayer neuralLayer : getAllLayers()) {
            total += neuralLayer.countParameters();
        }
        return total;
    }

    @Override
    public NeuralLayer getInputLayer() {
        return this.inputLayer;
    }

    @Override
    public NeuralLayer getOutputLayer() {
        return this.outputLayer;
    }
    @Override
    public Collection<NeuralLayer> getHiddenLayers() {
        return this.hiddenLayers == null ? Collections.emptyList() : Arrays.asList(this.hiddenLayers);
    }
}
