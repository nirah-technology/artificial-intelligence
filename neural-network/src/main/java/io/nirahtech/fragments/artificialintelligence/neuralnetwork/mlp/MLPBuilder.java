package io.nirahtech.fragments.artificialintelligence.neuralnetwork.mlp;

import java.util.ArrayList;
import java.util.List;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.NeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.NeuralNetwork;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.ActivationFunction;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.LayerType;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.optimizers.Optimizer;

/**
 * {@code MLPBuilder} est une classe permettant de construire une instance de
 * {@code FeedForwardMultiLayerPerceptronNeuralNetwork} en suivant le patron de conception "Builder".
 * Elle permet de configurer un réseau de neurones à propagation avant avec plusieurs couches cachées,
 * une fonction d'activation et un taux d'apprentissage ajustables.
 * <p>
 * Cette classe facilite la création d'un MLP (Multi-Layer Perceptron) en évitant une instanciation complexe.
 * </p>
 *
 * <h2>Exemple d'utilisation :</h2>
 * <pre>{@code
 * NeuralNetwork mlp = new MLPBuilder()
 *     .inputLayerSize(4)
 *     .addHiddenLayer(8)
 *     .addHiddenLayer(6)
 *     .outputLayerSize(2)
 *     .activationFunction(ActivationFunctions.RELU.getFunction())
 *     .learningRate(0.01)
 *     .build();
 * }</pre>
 *
 * @author Nirah-Tech
 * @version 1.0
 * @since 2025
 */
public final class MLPBuilder {

    /**
     * Nombre de caractéristiques en entrée du réseau.
     */
    private int featuresSize = 1;

    /**
     * Nombre de neurones dans la couche d'entrée.
     */
    private int inputLayerSize = 1;

    /**
     * Liste des tailles des couches cachées.
     */
    private final List<Integer> hiddenLayersSizes = new ArrayList<>();

    /**
     * Nombre de neurones dans la couche de sortie.
     */
    private int outputLayerSize = 1;

    /**
     * Fonction d'activation utilisée dans toutes les couches du réseau.
     * Par défaut, il s'agit de la fonction sigmoïde.
     */
    private ActivationFunction activationFunctionForInputLayer = null;
    private List<ActivationFunction> activationFunctionForHiddenLayers = new ArrayList<>();
    private ActivationFunction activationFunctionForOutputLayer = null;



    /**
     * Taux d'apprentissage utilisé pour la mise à jour des poids lors de l'entraînement.
     * Par défaut, il est fixé à 0.1.
     */
    private double learningRate = 0.1;

    private Optimizer optimizer = null;

    /**
     * Constructeur par défaut du {@code MLPBuilder}.
     * Initialise un builder vide avec des valeurs par défaut.
     */
    public MLPBuilder() {
    }

    /**
     * Définit la taille de la couche d'entrée du MLP.
     *
     * @param size Nombre de neurones dans la couche d'entrée.
     * @return {@code this} pour un chaînage fluide.
     */
    public MLPBuilder inputLayerSize(final int size) {
        this.inputLayerSize = size;
        if (this.featuresSize != size) {
            this.featuresSize = size;
        }
        return this;
    }

    /**
     * Définit la taille de la couche d'entrée du MLP et sa fonction d'activation.

     * @param size Nombre de neurones dans la couche de sortie.
     * @param function Fonction d'activation à utiliser.
     * @return {@code this} pour un chaînage fluide.
     */
    public MLPBuilder inputLayerSize(final int size, final ActivationFunction function) {
        this.activationFunctionForInputLayer = function;
        return this.inputLayerSize(size);
    }

    public MLPBuilder inputLayerSize(final LayerType layerType, final int size, final ActivationFunction function) {
        this.activationFunctionForInputLayer = function;
        return this.inputLayerSize(size);
    }

    /**
     * Définit la taille de la couche de sortie du MLP.
     *
     * @param size Nombre de neurones dans la couche de sortie.
     * @return {@code this} pour un chaînage fluide.
     */
    public MLPBuilder outputLayerSize(final int size) {
        this.outputLayerSize = size;
        return this;
    }
    

    /**
     * Définit la taille de la couche de sortie du MLP et sa fonction d'activation.
     * @param size Nombre de neurones dans la couche de sortie.
     * @param function Fonction d'activation à utiliser.
     * @return {@code this} pour un chaînage fluide.
     */
    public MLPBuilder outputLayerSize(final int size, final ActivationFunction function) {
        this.activationFunctionForOutputLayer = function;
        return this.outputLayerSize(size);
    }

    /**
     * Ajoute une couche cachée au réseau de neurones.
     *
     * @param size Nombre de neurones dans la couche cachée ajoutée.
     * @return {@code this} pour un chaînage fluide.
     */
    public MLPBuilder addHiddenLayer(final int size) {
        this.hiddenLayersSizes.add(size);
        this.activationFunctionForHiddenLayers.add(null);
        return this;
    }

    /**
     * Ajoute une couche caché dans le model
     * @param size Nombre de neuronnes à créer dans la couche.
     * @param function Fonction d'activation à déclencher dans la couche.
     * @return {@code this} pour un chaînage fluide.
     */
    public MLPBuilder addHiddenLayer(final int size, ActivationFunction function) {
        this.hiddenLayersSizes.add(size);
        this.activationFunctionForHiddenLayers.add(function);
        return this;
    }

    /**
     * Défini le nombre de fonctionnalité (caractéristiques) que prendre en entré la couche d'entrée.
     * @param size Nombre de neurones en entrée.
     * @return {@code this} pour un chaînage fluide.
     */
    public MLPBuilder featuresSize(final int size) {
        this.featuresSize = size;
        return this.inputLayerSize(size);
    }
    
    /**
     * Définit le taux d'apprentissage utilisé pour la mise à jour des poids.
     *
     * @param rate Taux d'apprentissage.
     * @return {@code this} pour un chaînage fluide.
     */
    public MLPBuilder learningRate(final double rate) {
        this.learningRate = rate;
        return this;
    }

    /**
     * Définit l'optimiseur utilisé pour l'entraînement du réseau.
     * @param optimizer Optimiseur à utiliser.
     * @return {@code this} pour un chaînage fluide.
     */
    public MLPBuilder optimizer(final Optimizer optimizer) {
        this.optimizer = optimizer;
        return this;
    }

    /**
     * Construit une instance de {@code FeedForwardMultiLayerPerceptronNeuralNetwork} avec les paramètres définis.
     *
     * @return Une nouvelle instance de {@code NeuralNetwork} représentant un MLP configuré.
     */
    public NeuralNetwork build() {
        // Création de la couche d'entrée
        final NeuralLayer inputLayer = NeuralLayer.of(this.featuresSize, this.inputLayerSize, this.activationFunctionForInputLayer);
        
        // Création des couches cachées
        final NeuralLayer[] hiddenLayers = new NeuralLayer[this.hiddenLayersSizes.size()];
        for (int i = 0; i < this.hiddenLayersSizes.size(); i++) {
            final int inputSize = (i == 0) ? this.inputLayerSize : this.hiddenLayersSizes.get(i - 1);
            hiddenLayers[i] = NeuralLayer.of(inputSize, this.hiddenLayersSizes.get(i), this.activationFunctionForHiddenLayers.get(i));
        }
        
        // Création de la couche de sortie
        final int lastHiddenLayerSize = this.hiddenLayersSizes.isEmpty() ? this.inputLayerSize : this.hiddenLayersSizes.get(this.hiddenLayersSizes.size() - 1);
        final NeuralLayer outputLayer = NeuralLayer.of(lastHiddenLayerSize, this.outputLayerSize, this.activationFunctionForOutputLayer);
        
        return new FeedForwardMultiLayerPerceptronNeuralNetwork(inputLayer, hiddenLayers, outputLayer, this.learningRate, this.optimizer);
    }
}
