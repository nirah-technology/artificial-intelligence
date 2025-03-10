package io.nirahtech.artificialintelligence.neuronalnetwork;

import java.util.ArrayList;
import java.util.List;

import io.nirahtech.artificialintelligence.neuronalnetwork.functions.ActivationFunction;

public final class NeuronalNetworkBuilder {
    private NeuronalLayer inputLayer;
    private List<NeuronalLayer> hiddenLayers;
    private NeuronalLayer outputLayer;

    NeuronalNetworkBuilder() {
        this.hiddenLayers = new ArrayList<>();
    }

    public NeuronalNetworkBuilder withInputLayer(final NeuronalLayer inputLayer) {
        this.inputLayer = inputLayer;
        return this;
    }

    public NeuronalNetworkBuilder withInputLayer(final int inputSizePerNeurone, final int totalNeuronesInLayer,
            final ActivationFunction<?> function) {
        final NeuronalLayer inputLayer = NeuronalLayer.of(inputSizePerNeurone, totalNeuronesInLayer, function);
        return this.withInputLayer(inputLayer);
    }

    public NeuronalNetworkBuilder addHiddenLayer(final NeuronalLayer hiddenLayer) {
        this.hiddenLayers.add(hiddenLayer);
        return this;
    }

    public NeuronalNetworkBuilder addHiddenLayer(final int inputSizePerNeurone, final int totalNeuronesInLayer,
            final ActivationFunction<?> function) {
        final NeuronalLayer hiddenLayer = NeuronalLayer.of(inputSizePerNeurone, totalNeuronesInLayer, function);
        return this.addHiddenLayer(hiddenLayer);
    }

    public NeuronalNetworkBuilder withOutputLayer(final NeuronalLayer outputLayer) {
        this.outputLayer = outputLayer;
        return this;
    }

    public NeuronalNetworkBuilder withOutputLayer(final int inputSizePerNeurone, final int totalNeuronesInLayer,
            final ActivationFunction<?> function) {
        final NeuronalLayer outputLayer = NeuronalLayer.of(inputSizePerNeurone, totalNeuronesInLayer, function);
        return this.withOutputLayer(outputLayer);
    }

    public NeuronalNetwork build() {
        return new NeuronalNetwork(this.inputLayer, this.hiddenLayers.toArray(new NeuronalLayer[0]), this.outputLayer);
    }

}
