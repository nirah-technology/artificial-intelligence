package io.nirahtech.artificialintelligence.neuralnetwork.transformers.gpt;

import java.util.stream.IntStream;

import io.nirahtech.artificialintelligence.neuralnetwork.NeuralNetwork;
import io.nirahtech.artificialintelligence.neuralnetwork.NeuralNetworkFactory;
import io.nirahtech.artificialintelligence.neuralnetwork.functions.ActivationFunctions;
import io.nirahtech.artificialintelligence.neuralnetwork.mlp.MLPBuilder;
import io.nirahtech.artificialintelligence.neuralnetwork.transformers.bert.MultiHeadAttention;

public class TransformerBlock {
    private static final double EPSILON = 1e-8; // Valeur très petite pour éviter les erreurs numériques

    private MultiHeadAttention multiHeadAttention;
    private NeuralNetwork feedForwardNetwork;

    public TransformerBlock(int inputDim, int outputDim, int numHeads, int totalHiddenLayers) {
        this.multiHeadAttention = new MultiHeadAttention(inputDim, outputDim, numHeads);
        MLPBuilder builder = NeuralNetworkFactory.multiLayerPerceptron()
                .inputLayerSize(inputDim)
                .outputLayerSize(outputDim)
                .activationFunction(ActivationFunctions.RELU.getFunction());
        for (int i = 0; i < totalHiddenLayers; i++) {
            builder.addHiddenLayer(inputDim * 6);
        }
        this.feedForwardNetwork = builder.build();
    }

    public double[] forward(double[] input) {
        // Application de la multi-head attention
        double[] attentionOutput = multiHeadAttention.applyMultiHeadAttention(input);

        // Connexion résiduelle (ajout de l'entrée d'origine)
        attentionOutput = add(input, attentionOutput);

        // Normalisation après attention
        attentionOutput = layerNormalization(attentionOutput);

        // Application de la couche feed-forward
        double[] feedForwardOutput = feedForwardNetwork.evaluate(attentionOutput);

        // Connexion résiduelle
        feedForwardOutput = add(attentionOutput, feedForwardOutput);

        // Normalisation après feed-forward
        return layerNormalization(feedForwardOutput);
    }

    private double[] add(double[] a, double[] b) {
        return IntStream.range(0, a.length)
                .mapToDouble(i -> a[i] + b[i])
                .toArray();
    }

    private double[] layerNormalization(double[] input) {
        // Calcul de la moyenne et de l'écart-type de l'entrée
        double mean = 0;
        double variance = 0;
        int length = input.length;

        // Calcul de la moyenne
        for (double value : input) {
            mean += value;
        }
        mean /= length;

        // Calcul de la variance
        for (double value : input) {
            variance += Math.pow(value - mean, 2);
        }
        variance /= length;

        // Calcul de l'écart-type (stddev)
        double stddev = Math.sqrt(variance + EPSILON);

        // Appliquer la normalisation
        double[] normalized = new double[length];
        for (int i = 0; i < length; i++) {
            normalized[i] = (input[i] - mean) / stddev;
        }

        // Retourner les valeurs normalisées
        return normalized;
    }

}
