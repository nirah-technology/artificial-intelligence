package io.nirahtech.artificialintelligence.neuronalnetwork;

import java.util.ArrayList;
import java.util.List;

import io.nirahtech.artificialintelligence.neuronalnetwork.functions.ActivationFunction;
import io.nirahtech.artificialintelligence.neuronalnetwork.functions.ActivationFunctions;
import io.nirahtech.artificialintelligence.neuronalnetwork.mlp.FeedForwardMultiLayerPerceptronNeuronalNetwork;

public final class NeuronalNetworkBuilder {
    private int inputLayerSize;
    private final List<Integer> hiddenLayersSizes = new ArrayList<>();
    private int outputLayerSize;
    private ActivationFunction activationFunction = ActivationFunctions.SIGMOIDE.getFunction();
    private double learningRate = 0.1;

    public NeuronalNetworkBuilder() {
    }

    public NeuronalNetworkBuilder inputLayerSize(final int size) {
        this.inputLayerSize = size;
        return this;
    }

    public NeuronalNetworkBuilder outputLayerSize(final int size) {
        this.outputLayerSize = size;
        return this;
    }

    public NeuronalNetworkBuilder addHiddenLayer(final int size) {
        this.hiddenLayersSizes.add(size);
        return this;
    }
    
    public NeuronalNetworkBuilder activationFunction(final ActivationFunction function) {
        this.activationFunction = function;
        return this;
    }
    
    public NeuronalNetworkBuilder learningRate(final double rate) {
        this.learningRate = rate;
        return this;
    }

    public NeuronalNetwork build() {
        // Création de la couche d'entrée
        final NeuronalLayer inputLayer = NeuronalLayer.of(this.inputLayerSize, this.inputLayerSize, this.activationFunction);
        
        // Création des couches cachées
        final NeuronalLayer[] hiddenLayers = new NeuronalLayer[this.hiddenLayersSizes.size()];
        for (int i = 0; i < this.hiddenLayersSizes.size(); i++) {
            final int inputSize = (i == 0) ? this.inputLayerSize : this.hiddenLayersSizes.get(i - 1);
            hiddenLayers[i] = NeuronalLayer.of(inputSize, this.hiddenLayersSizes.get(i), this.activationFunction);
        }
        
        // Création de la couche de sortie
        final int lastHiddenLayerSize = this.hiddenLayersSizes.isEmpty() ? this.inputLayerSize : this.hiddenLayersSizes.get(this.hiddenLayersSizes.size() - 1);
        final NeuronalLayer outputLayer = NeuronalLayer.of(lastHiddenLayerSize, this.outputLayerSize, this.activationFunction);
        
        return new FeedForwardMultiLayerPerceptronNeuronalNetwork(inputLayer, hiddenLayers, outputLayer, this.learningRate);
    }
}

