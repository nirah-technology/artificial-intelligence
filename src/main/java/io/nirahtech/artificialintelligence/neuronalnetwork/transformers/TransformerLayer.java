package io.nirahtech.artificialintelligence.neuronalnetwork.transformers;

import java.util.Random;

import io.nirahtech.artificialintelligence.neuronalnetwork.functions.ActivationFunctions;
import io.nirahtech.artificialintelligence.neuronalnetwork.mlp.FeedForwardMultiLayerPerceptronNeuronalNetwork;
import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.bert.MultiHeadAttention;
import io.nirahtech.artificialintelligence.utils.MatrixUtils;

public final class TransformerLayer {
    private final MultiHeadAttention attention;
    private final FeedForwardMultiLayerPerceptronNeuronalNetwork ffNetwork;
    private final int hiddenSize;
    private final double[][] Wq; // Matrice pour Q
    private final double[][] Wk; // Matrice pour K
    private final double[][] Wv; // Matrice pour V
    private final double[][] Wo; // Matrice pour la sortie de l'attention
    private final double[] gammaAttention; // Facteur de gain pour la normalisation après l'attention
    private final double[] betaAttention; // Biais pour la normalisation après l'attention
    private final double[] gammaFF; // Facteur de gain pour la normalisation après le feed-forward
    private final double[] betaFF; // Biais pour la normalisation après le feed-forward
    private static final double EPSILON = 1e-8;

    private final Tensor attentionWeightsTensor;

    // Variables pour stocker les sorties intermédiaires nécessaires à la rétropropagation
    private double[][] lastInput;
    private double[][] lastQ;
    private double[][] lastK;
    private double[][] lastV;
    private double[][] lastAttentionOutput;
    private double[][] lastOutputAfterAttention;
    private double[][] lastFeedForwardResultMatrix;
    private double[][] lastFeedForwardResidual;
    private double[][] lastFinalOutput;

    public TransformerLayer(int numHeads, int hiddenSize) {
        this.hiddenSize = hiddenSize;
        this.attention = new MultiHeadAttention(hiddenSize, hiddenSize, numHeads);
        this.ffNetwork = (FeedForwardMultiLayerPerceptronNeuronalNetwork) FeedForwardMultiLayerPerceptronNeuronalNetwork.builder()
                .inputLayerSize(hiddenSize)
                .outputLayerSize(hiddenSize)
                .activationFunction(ActivationFunctions.RELU.getFunction())
                .addHiddenLayer(hiddenSize * 4) // Increase size of hidden Layer
                .build();
        System.out.println("TransformerLayer creating...");
        // Initialisation aléatoire des matrices Wq, Wk, Wv et Wo
        this.Wq = initializeWeightMatrix();
        this.Wk = initializeWeightMatrix();
        this.Wv = initializeWeightMatrix();
        this.Wo = initializeWeightMatrix();

        // Initialisation des paramètres gamma et beta pour la normalisation de couche
        this.gammaAttention = new double[hiddenSize];
        this.betaAttention = new double[hiddenSize];
        this.gammaFF = new double[hiddenSize];
        this.betaFF = new double[hiddenSize];
        this.attentionWeightsTensor = Tensor.random(numHeads, hiddenSize, hiddenSize);
        initializeNormalizationParams();
        System.out.println("TransformerLayer created");
    }

    private double[][] initializeWeightMatrix() {
        Random rand = new Random();
        double[][] matrix = new double[hiddenSize][hiddenSize];
        for (int i = 0; i < hiddenSize; i++) {
            for (int j = 0; j < hiddenSize; j++) {
                matrix[i][j] = rand.nextGaussian() * 0.01; // Initialisation avec une distribution normale centrée sur 0.
            }
        }
        return matrix;
    }

    private void initializeNormalizationParams() {
        Random rand = new Random();
        for (int i = 0; i < hiddenSize; i++) {
            gammaAttention[i] = 0.1 * rand.nextGaussian(); // Initialisation avec une petite valeur aléatoire
            betaAttention[i] = 0.0; // Tu peux aussi initialiser beta de manière aléatoire si nécessaire
            gammaFF[i] = 0.1 * rand.nextGaussian();
            betaFF[i] = 0.0;
        }
    }


    public double[][] apply(double[][] input) {
        // --- Multi-Head Attention ---
        // Stocker l'entrée
        this.lastInput = input;

        // Appliquer la transformation linéaire pour Q, K, V
        this.lastQ = applyLinearTransformation(input, AttentionType.Q);
        this.lastK = applyLinearTransformation(input, AttentionType.K);
        this.lastV = applyLinearTransformation(input, AttentionType.V);

        // Calcul de l'attention
        this.lastAttentionOutput = attention.attention(lastQ, lastK, lastV);

        // Re-projection de la sortie de l'attention
        this.lastAttentionOutput = MatrixUtils.matrixMultiply(lastAttentionOutput, Wo);

        // Connexion résiduelle et normalisation de couche
        double[][] attentionResidual = add(input, lastAttentionOutput);
        this.lastOutputAfterAttention = applyLayerNormalization(attentionResidual, gammaAttention, betaAttention);

        // --- Feed-Forward Network ---
        // Passer à travers le réseau feed-forward
        double[] outputAfterAttentionVector = MatrixUtils.matrixToVector(lastOutputAfterAttention);
        double[] feedForwardResult = ffNetwork.evaluate(outputAfterAttentionVector);
        this.lastFeedForwardResultMatrix = MatrixUtils.vectorToMatrix(feedForwardResult, lastOutputAfterAttention.length, hiddenSize);

        // Connexion résiduelle et normalisation de couche
        this.lastFeedForwardResidual = add(lastOutputAfterAttention, lastFeedForwardResultMatrix);
        this.lastFinalOutput = applyLayerNormalization(lastFeedForwardResidual, gammaFF, betaFF);

        return lastFinalOutput;
    }

    private double[][] applyLinearTransformation(double[][] input, AttentionType type) {
        switch (type) {
            case Q:
                return MatrixUtils.matrixMultiply(input, Wq);
            case K:
                return MatrixUtils.matrixMultiply(input, Wk);
            case V:
                return MatrixUtils.matrixMultiply(input, Wv);
            default:
                throw new IllegalArgumentException("Invalid Attention Type");
        }
    }

    private double[][] applyLayerNormalization(double[][] input, double[] gamma, double[] beta) {
        int seqLength = input.length;
        int featureDim = input[0].length;
        double[][] normalized = new double[seqLength][featureDim];

        for (int i = 0; i < seqLength; i++) {
            double mean = 0;
            for (double value : input[i]) {
                mean += value;
            }
            mean /= featureDim;

            double variance = 0;
            for (double value : input[i]) {
                variance += Math.pow(value - mean, 2);
            }
            variance /= featureDim;

            double stddev = Math.sqrt(variance + EPSILON);

            for (int j = 0; j < featureDim; j++) {
                normalized[i][j] = gamma[j] * ((input[i][j] - mean) / stddev) + beta[j];
            }
        }

        return normalized;
    }

    private double[][] add(double[][] a, double[][] b) {
        int rows = a.length;
        int cols = a[0].length;
        double[][] result = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }
        return result;
    }

     public double[][] backpropagate(double[][] layerGradientMatrix, double[][] previousLayerOutput) {
        // Backpropagation through Layer Normalization (FF)
        double[][] dFeedForwardResidual = backpropagateLayerNormalization(layerGradientMatrix, lastFinalOutput, gammaFF, betaFF);
        
        // Backpropagation through residual connection (FF)
        double[][] dFeedForwardResultMatrix = dFeedForwardResidual;
        double[][] dLastOutputAfterAttention = add(dFeedForwardResidual, new double[dFeedForwardResidual.length][dFeedForwardResidual[0].length]);
         
        // Backpropagation through the FF network
        double[] dFeedForwardResultVector = MatrixUtils.matrixToVector(dFeedForwardResultMatrix);
        double[] dOutputAfterAttentionVector = ffNetwork.backPropagate(dFeedForwardResultVector);
        double[][] dOutputAfterAttention = MatrixUtils.vectorToMatrix(dOutputAfterAttentionVector, dLastOutputAfterAttention.length, hiddenSize);


        // Backpropagation through Layer Normalization (Attention)
        double[][] dAttentionResidual = add(dOutputAfterAttention, dLastOutputAfterAttention);
        double[][] dAttentionOutput = backpropagateLayerNormalization(dAttentionResidual, lastOutputAfterAttention, gammaAttention, betaAttention);

        // Backpropagation through residual connection (Attention)
        double[][] dInput = add(dAttentionOutput, new double[dAttentionOutput.length][dAttentionOutput[0].length]);

        // Backpropagation through Wo
        double[][] dWo = MatrixUtils.matrixMultiply(MatrixUtils.transpose(lastAttentionOutput), dAttentionOutput);
        double[][] dLastAttentionOutput = MatrixUtils.matrixMultiply(dAttentionOutput, MatrixUtils.transpose(Wo));

        // Backpropagation through Multi-Head Attention
        double[][] dQ = new double[lastQ.length][hiddenSize];
        double[][] dK = new double[lastK.length][hiddenSize];
        double[][] dV = new double[lastV.length][hiddenSize];
        attention.backpropagate(dLastAttentionOutput, dQ, dK, dV);

        // Backpropagation through Wq, Wk, Wv
        double[][] dWq = MatrixUtils.matrixMultiply(MatrixUtils.transpose(lastInput), dQ);
        double[][] dWk = MatrixUtils.matrixMultiply(MatrixUtils.transpose(lastInput), dK);
        double[][] dWv = MatrixUtils.matrixMultiply(MatrixUtils.transpose(lastInput), dV);

        // Update weights and biases (implementation details for weight updates are omitted)

        return dInput; // Return the gradients for the input
    }

    private double[][] backpropagateLayerNormalization(double[][] dOutput, double[][] output, double[] gamma, double[] beta) {
        int seqLength = output.length;
        int featureDim = output[0].length;
        double[][] dInput = new double[seqLength][featureDim];

        for (int i = 0; i < seqLength; i++) {
            double mean = 0;
            for (double value : output[i]) {
                mean += value;
            }
            mean /= featureDim;

            double variance = 0;
            for (double value : output[i]) {
                variance += Math.pow(value - mean, 2);
            }
            variance /= featureDim;

            double stddev = Math.sqrt(variance + EPSILON);

            double[] dNormalized = new double[featureDim];
            for (int j = 0; j < featureDim; j++) {
                dNormalized[j] = dOutput[i][j] * gamma[j];
            }

            double sum_dNormalized_times_input_minus_mean = 0;
            for (int j = 0; j < featureDim; j++) {
                sum_dNormalized_times_input_minus_mean += dNormalized[j] * (output[i][j] - mean);
            }

            for (int j = 0; j < featureDim; j++) {
                dInput[i][j] = (1.0 / stddev) * (dNormalized[j] - (sum_dNormalized_times_input_minus_mean * (output[i][j] - mean)) / Math.pow(stddev, 2) / featureDim - (dNormalized[j] - sum_dNormalized_times_input_minus_mean / featureDim) / stddev / featureDim);
            }
        }

        return dInput;
    }

}
