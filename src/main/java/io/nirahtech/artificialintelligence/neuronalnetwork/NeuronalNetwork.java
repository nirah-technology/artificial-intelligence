package io.nirahtech.artificialintelligence.neuronalnetwork;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class NeuronalNetwork implements Trainer {
    private final NeuronalLayer inputLayer;
    private final NeuronalLayer[] hiddenLayers;
    private final NeuronalLayer outputLayer;

    NeuronalNetwork(final NeuronalLayer inputLayer, final NeuronalLayer[] hiddenLayers, final NeuronalLayer outputLayer) {
        Objects.requireNonNull(inputLayer);
        Objects.requireNonNull(hiddenLayers);
        Objects.requireNonNull(outputLayer);
        this.inputLayer = inputLayer;
        this.hiddenLayers = hiddenLayers;
        this.outputLayer = outputLayer;
    }

    public double[] evaluate(final double[] input) {
        double[] inputForLayer = input;
        double[] outputForLayer;
        this.clear();
        outputForLayer = this.inputLayer.evaluate(inputForLayer);
        inputForLayer = outputForLayer;
        for (final NeuronalLayer hiddenLayer : this.hiddenLayers) {
            outputForLayer = hiddenLayer.evaluate(inputForLayer);
            inputForLayer = outputForLayer;
        }
        outputForLayer = this.outputLayer.evaluate(inputForLayer);
        return outputForLayer;
    }

    public void clear() {
        for (NeuronalLayer neuronalLayer : hiddenLayers) {
            neuronalLayer.clear();
        }
    }

    @Override
    public void train(double[][] inputs, double[][] expectedOutputs, int epochs) {
        for (int epoch = 0; epoch < epochs; epoch++) {
            double totalError = 0.0;
            for (int i = 0; i < inputs.length; i++) {
                double[] outputs = this.evaluate(inputs[i]);
                double[] errors = new double[outputs.length];

                for (int j = 0; j < outputs.length; j++) {
                    errors[j] = expectedOutputs[i][j] - outputs[j];
                    totalError += Math.pow(errors[j], 2);
                }

                this.backPropagate(errors);
            }
        }
    }

    private void backPropagate(double[] outputsErrors) {
        double[] errors = outputsErrors;
        final List<NeuronalLayer> layers = new ArrayList<>();
        layers.add(this.inputLayer);
        layers.addAll(List.of(this.hiddenLayers));
        layers.add(this.outputLayer);
        
        Collections.reverse(layers);

        for (NeuronalLayer layer : layers) {
            double[] nextErrors = new double[layer.getNeurones()[0].getWeights().length];
            for (int i = 0; i < layer.getNeurones().length; i++) {
                final Neurone neurone = layer.getNeurone(i);
                double delta = errors[i] * neurone.getActivationFunction().derivative(neurone.getLastSum());

                // Not finished
            }
        }
    }

    public static final NeuronalNetworkBuilder builder() {
        return new NeuronalNetworkBuilder();
    }

}
