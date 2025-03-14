package io.nirahtech.fragments.artificialintelligence.nlp.bert;

import java.util.Random;
import java.util.logging.Logger;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.NeuralNetworkFactory;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.ActivationFunctions;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.mlp.FeedForwardMultiLayerPerceptronNeuralNetwork;
import io.nirahtech.fragments.artificialintelligence.nlp.common.AttentionType;
import io.nirahtech.fragments.artificialintelligence.nlp.common.MultiHeadAttention;
import io.nirahtech.fragments.artificialintelligence.nlp.common.Tensor;
import io.nirahtech.fragments.artificialintelligence.utils.MatrixUtils;

public final class TransformerLayer {
    private static final Logger LOGGER = Logger.getLogger(TransformerLayer.class.getName());

    private final MultiHeadAttention attention;
    private final FeedForwardMultiLayerPerceptronNeuralNetwork ffNetwork;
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

    // Variables pour stocker les sorties intermédiaires nécessaires à la
    // rétropropagation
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
        LOGGER.info("Creating TransformerLayer with:");
        LOGGER.info("  - numHeads: " + numHeads);
        LOGGER.info("  - hiddenSize: " + hiddenSize);

        this.hiddenSize = hiddenSize;
        this.attention = new MultiHeadAttention(hiddenSize, hiddenSize, numHeads);
        this.ffNetwork = (FeedForwardMultiLayerPerceptronNeuralNetwork) NeuralNetworkFactory.multiLayerPerceptron()
                .inputLayerSize(hiddenSize)
                .outputLayerSize(hiddenSize)
                .addHiddenLayer(hiddenSize * 4, ActivationFunctions.RELU.getFunction()) // Increase size of hidden Layer
                .build();

        LOGGER.fine("TransformerLayer - Initializing weight matrices.");
        // Initialisation aléatoire des matrices Wq, Wk, Wv et Wo
        this.Wq = initializeWeightMatrix();
        this.Wk = initializeWeightMatrix();
        this.Wv = initializeWeightMatrix();
        this.Wo = initializeWeightMatrix();
        LOGGER.finest("TransformerLayer - Weight matrices initialized.");

        LOGGER.fine("TransformerLayer - Initializing normalization parameters.");
        // Initialisation des paramètres gamma et beta pour la normalisation de couche
        this.gammaAttention = new double[hiddenSize];
        this.betaAttention = new double[hiddenSize];
        this.gammaFF = new double[hiddenSize];
        this.betaFF = new double[hiddenSize];
        this.attentionWeightsTensor = Tensor.random(numHeads, hiddenSize, hiddenSize);
        initializeNormalizationParams();
        LOGGER.fine("TransformerLayer - Normalization parameters initialized.");
        LOGGER.info("TransformerLayer created.");
    }

    private double[][] initializeWeightMatrix() {
        LOGGER.finest("Initializing a weight matrix.");
        Random rand = new Random();
        double[][] matrix = new double[hiddenSize][hiddenSize];
        for (int i = 0; i < hiddenSize; i++) {
            for (int j = 0; j < hiddenSize; j++) {
                matrix[i][j] = rand.nextGaussian() * 0.01; // Initialisation avec une distribution normale centrée sur
                                                           // 0.
            }
        }
        LOGGER.finest("Weight matrix initialized.");
        return matrix;
    }

    private void initializeNormalizationParams() {
        LOGGER.finest("Initializing normalization parameters (gamma and beta).");
        Random rand = new Random();
        for (int i = 0; i < hiddenSize; i++) {
            gammaAttention[i] = 0.1 * rand.nextGaussian(); // Initialisation avec une petite valeur aléatoire
            betaAttention[i] = 0.0; // Tu peux aussi initialiser beta de manière aléatoire si nécessaire
            gammaFF[i] = 0.1 * rand.nextGaussian();
            betaFF[i] = 0.0;
        }
        LOGGER.finest("Normalization parameters initialized.");
    }

    public double[][] apply(double[][] input) {
        LOGGER.fine("Applying TransformerLayer.");

        LOGGER.finest("  - Storing the input.");
        // --- Multi-Head Attention ---
        // Stocker l'entrée
        this.lastInput = input;
        LOGGER.finest("  - Input stored. Dimensions: [" + lastInput.length + "x" + lastInput[0].length + "]");

        LOGGER.finest("  - Applying linear transformation for Q, K, V.");
        // Appliquer la transformation linéaire pour Q, K, V
        this.lastQ = applyLinearTransformation(input, AttentionType.Q);
        LOGGER.finest("    - Q applied. Dimensions: [" + lastQ.length + "x" + lastQ[0].length + "]");
        this.lastK = applyLinearTransformation(input, AttentionType.K);
        LOGGER.finest("    - K applied. Dimensions: [" + lastK.length + "x" + lastK[0].length + "]");
        this.lastV = applyLinearTransformation(input, AttentionType.V);
        LOGGER.finest("    - V applied. Dimensions: [" + lastV.length + "x" + lastV[0].length + "]");

        LOGGER.finest("  - Calculating attention.");
        // Calcul de l'attention
        this.lastAttentionOutput = attention.attention(lastQ, lastK, lastV);
        LOGGER.finest("  - Attention calculated. Dimensions: [" + lastAttentionOutput.length + "x"
                + lastAttentionOutput[0].length + "]");

        LOGGER.finest("  - Re-projecting the output of the attention.");
        // Re-projection de la sortie de l'attention
        this.lastAttentionOutput = MatrixUtils.matrixMultiply(lastAttentionOutput, Wo);
        LOGGER.finest("  - Attention output re-projected. Dimensions: [" + lastAttentionOutput.length + "x"
                + lastAttentionOutput[0].length + "]");

        LOGGER.finest("  - Applying residual connection and layer normalization (attention).");
        // Connexion résiduelle et normalisation de couche
        double[][] attentionResidual = add(input, lastAttentionOutput);
        this.lastOutputAfterAttention = applyLayerNormalization(attentionResidual, gammaAttention, betaAttention);
        LOGGER.finest("  - Residual connection and layer normalization (attention) applied. Dimensions: ["
                + lastOutputAfterAttention.length + "x" + lastOutputAfterAttention[0].length + "]");

        LOGGER.finest("  - Applying Feed-Forward Network.");
        // --- Feed-Forward Network ---
        // Passer à travers le réseau feed-forward
        double[] outputAfterAttentionVector = MatrixUtils.matrixToVector(lastOutputAfterAttention);
        double[] feedForwardResult = ffNetwork.evaluate(outputAfterAttentionVector);
        this.lastFeedForwardResultMatrix = MatrixUtils.vectorToMatrix(feedForwardResult,
                lastOutputAfterAttention.length, hiddenSize);
        LOGGER.finest("  - Feed-Forward Network applied. Dimensions: [" + lastFeedForwardResultMatrix.length + "x"
                + lastFeedForwardResultMatrix[0].length + "]");

        LOGGER.finest("  - Applying residual connection and layer normalization (FF).");
        // Connexion résiduelle et normalisation de couche
        this.lastFeedForwardResidual = add(lastOutputAfterAttention, lastFeedForwardResultMatrix);
        this.lastFinalOutput = applyLayerNormalization(lastFeedForwardResidual, gammaFF, betaFF);
        LOGGER.finest("  - Residual connection and layer normalization (FF) applied. Dimensions: [" + lastFinalOutput.length
                + "x" + lastFinalOutput[0].length + "]");

        LOGGER.fine("TransformerLayer applied.");
        return lastFinalOutput;
    }

    private double[][] applyLinearTransformation(double[][] input, AttentionType type) {
        LOGGER.finest("    - Applying linear transformation for " + type + ".");
        switch (type) {
            case Q:
                LOGGER.finest("      - Multiplying input with Wq. Input dimensions: [" + input.length + "x"
                        + input[0].length + "], Wq dimensions: [" + Wq.length + "x" + Wq[0].length + "]");
                return MatrixUtils.matrixMultiply(input, Wq);
            case K:
                LOGGER.finest("      - Multiplying input with Wk. Input dimensions: [" + input.length + "x"
                        + input[0].length + "], Wk dimensions: [" + Wk.length + "x" + Wk[0].length + "]");
                return MatrixUtils.matrixMultiply(input, Wk);
            case V:
                LOGGER.finest("      - Multiplying input with Wv. Input dimensions: [" + input.length + "x"
                        + input[0].length + "], Wv dimensions: [" + Wv.length + "x" + Wv[0].length + "]");
                return MatrixUtils.matrixMultiply(input, Wv);
            default:
                LOGGER.severe("Invalid Attention Type: " + type);
                throw new IllegalArgumentException("Invalid Attention Type");
        }
    }

    private double[][] applyLayerNormalization(double[][] input, double[] gamma, double[] beta) {
        LOGGER.finest("Applying Layer Normalization. Input dimensions: [" + input.length + "x" + input[0].length + "]");
        int seqLength = input.length;
        int featureDim = input[0].length;
        double[][] normalized = new double[seqLength][featureDim];

        for (int i = 0; i < seqLength; i++) {
            LOGGER.finest("  - Normalizing sequence element: " + (i + 1) + "/" + seqLength);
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
                LOGGER.finest("    - Normalized feature: " + (j + 1) + "/" + featureDim);
            }
        }

        LOGGER.finest("Layer Normalization applied.");
        return normalized;
    }

    private double[][] add(double[][] a, double[][] b) {
        LOGGER.finest("Adding two matrices. Matrix A dimensions: [" + a.length + "x" + a[0].length
                + "], Matrix B dimensions: [" + b.length + "x" + b[0].length + "]");
        int rows = a.length;
        int cols = a[0].length;
        double[][] result = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }
        LOGGER.finest("Matrix addition completed. Result dimensions: [" + result.length + "x" + result[0].length + "]");
        return result;
    }

    public double[][] backpropagate(double[][] layerGradientMatrix, double[][] previousLayerOutput) {
        LOGGER.fine("Starting backpropagation in TransformerLayer.");
        LOGGER.finest("  - Backpropagating through Layer Normalization (FF).");
        // Backpropagation through Layer Normalization (FF)
        double[][] dFeedForwardResidual = backpropagateLayerNormalization(layerGradientMatrix, lastFinalOutput, gammaFF,
                betaFF);

        LOGGER.finest("  - Backpropagating through residual connection (FF).");
        // Backpropagation through residual connection (FF)
        double[][] dFeedForwardResultMatrix = dFeedForwardResidual;
        double[][] dLastOutputAfterAttention = add(dFeedForwardResidual,
                new double[dFeedForwardResidual.length][dFeedForwardResidual[0].length]);

        LOGGER.finest("  - Backpropagating through the FF network.");
        // Backpropagation through the FF network
        double[] dFeedForwardResultVector = MatrixUtils.matrixToVector(dFeedForwardResultMatrix);
        double[] dOutputAfterAttentionVector = ffNetwork.backPropagate(dFeedForwardResultVector);
        double[][] dOutputAfterAttention = MatrixUtils.vectorToMatrix(dOutputAfterAttentionVector,
                dLastOutputAfterAttention.length, hiddenSize);

        LOGGER.finest("  - Backpropagating through Layer Normalization (Attention).");
        // Backpropagation through Layer Normalization (Attention)
        double[][] dAttentionResidual = add(dOutputAfterAttention, dLastOutputAfterAttention);
        double[][] dAttentionOutput = backpropagateLayerNormalization(dAttentionResidual, lastOutputAfterAttention,
                gammaAttention, betaAttention);

        LOGGER.finest("  - Backpropagating through residual connection (Attention).");
        // Backpropagation through residual connection (Attention)
        double[][] dInput = add(dAttentionOutput, new double[dAttentionOutput.length][dAttentionOutput[0].length]);

        LOGGER.finest("  - Backpropagating through Wo.");
        // Backpropagation through Wo
        double[][] dWo = MatrixUtils.matrixMultiply(MatrixUtils.transpose(lastAttentionOutput), dAttentionOutput);
        double[][] dLastAttentionOutput = MatrixUtils.matrixMultiply(dAttentionOutput, MatrixUtils.transpose(Wo));

        LOGGER.finest("  - Backpropagating through Multi-Head Attention.");
        // Backpropagation through Multi-Head Attention
        double[][] dQ = new double[lastQ.length][hiddenSize];
        double[][] dK = new double[lastK.length][hiddenSize];
        double[][] dV = new double[lastV.length][hiddenSize];
        attention.backpropagate(dLastAttentionOutput, dQ, dK, dV);

        LOGGER.finest("  - Backpropagating through Wq, Wk, Wv.");
        // Backpropagation through Wq, Wk, Wv
        double[][] dWq = MatrixUtils.matrixMultiply(MatrixUtils.transpose(lastInput), dQ);
        double[][] dWk = MatrixUtils.matrixMultiply(MatrixUtils.transpose(lastInput), dK);
        double[][] dWv = MatrixUtils.matrixMultiply(MatrixUtils.transpose(lastInput), dV);

        // Update weights and biases (implementation details for weight updates are
        // omitted)
        LOGGER.fine("Finished backpropagation in TransformerLayer.");
        return dInput; // Return the gradients for the input
    }

    private double[][] backpropagateLayerNormalization(double[][] dOutput, double[][] output, double[] gamma,
            double[] beta) {
        LOGGER.finest("    - Backpropagating through Layer Normalization.");
        int seqLength = output.length;
        int featureDim = output[0].length;
        double[][] dInput = new double[seqLength][featureDim];

        for (int i = 0; i < seqLength; i++) {
            LOGGER.finest("    - Processing sequence element: " + (i + 1) + "/" + seqLength);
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
                LOGGER.finest("        - dNormalized computed for feature: " + (j + 1) + " / " + featureDim);
            }

            double sum_dNormalized_times_input_minus_mean = 0;
            for (int j = 0; j < featureDim; j++) {
                sum_dNormalized_times_input_minus_mean += dNormalized[j] * (output[i][j] - mean);
            }
            LOGGER.finest("        - sum_dNormalized_times_input_minus_mean = " + sum_dNormalized_times_input_minus_mean);

            for (int j = 0; j < featureDim; j++) {
                LOGGER.finest("        - Calculating dInput for feature: " + (j + 1) + " / " + featureDim);
                dInput[i][j] = (1.0 / stddev) * (dNormalized[j]
                        - (sum_dNormalized_times_input_minus_mean * (output[i][j] - mean)) / Math.pow(stddev, 2)
                                / featureDim
                        - (dNormalized[j] - sum_dNormalized_times_input_minus_mean / featureDim) / stddev / featureDim);
            }
        }

        return dInput;
    }

}