package io.nirahtech.fragments.artificialintelligence.nlp.bert;

import java.util.logging.Logger;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.optimizers.AdamOptimizer;
import io.nirahtech.fragments.artificialintelligence.utils.MatrixUtils;


public class Backpropagation {
    private static final Logger LOGGER = Logger.getLogger(Backpropagation.class.getName());

    private final AdamOptimizer optimizer;

    public Backpropagation(AdamOptimizer optimizer) {
        LOGGER.info("Initializing Backpropagation with AdamOptimizer.");
        this.optimizer = optimizer;
        LOGGER.info("Backpropagation initialized.");
    }

    public void backpropagate(double[] encodedOutput, double[] predictedLabels, double[][] weights) {
        LOGGER.info("Starting backpropagation.");
        LOGGER.fine("  - encodedOutput length: " + encodedOutput.length);
        LOGGER.fine("  - predictedLabels length: " + predictedLabels.length);
        LOGGER.fine("  - weights dimensions: [" + weights.length + "x" + weights[0].length + "]");
        
        // Calcul des gradients pour les poids de la couche linéaire
        LOGGER.finest("Computing gradients for linear layer weights.");
        double[] gradients = computeGradients(MatrixUtils.matrixToVector(weights), predictedLabels);
        LOGGER.finest("Gradients computed. Number of gradients: " + gradients.length);

        // Mise à jour des poids et biais via la descente de gradient
        LOGGER.finest("Updating weights and biases using gradient descent.");
        optimizer.updateWeights(MatrixUtils.matrixToVector(weights), gradients);
        LOGGER.finest("Weights and biases updated.");
        
        LOGGER.info("Backpropagation completed.");
    }

    private double[] computeGradients(double[] predictions, double[] labels) {
        LOGGER.fine("Computing gradients.");
        LOGGER.finest("  - predictions length: " + predictions.length);
        LOGGER.finest("  - labels length: " + labels.length);
        double[] gradients = new double[predictions.length];
        for (int i = 0; i < predictions.length; i++) {
            gradients[i] = predictions[i] - labels[i]; // Calcul simple du gradient pour l'exemple
        }
        LOGGER.fine("Gradients computed.");
        return gradients;
    }
}
