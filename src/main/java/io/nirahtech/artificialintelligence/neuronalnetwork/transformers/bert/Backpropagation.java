package io.nirahtech.artificialintelligence.neuronalnetwork.transformers.bert;

import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.optimizers.AdamOptimizer;
import io.nirahtech.artificialintelligence.utils.Log;
import io.nirahtech.artificialintelligence.utils.MatrixUtils;

public class Backpropagation {

    private final AdamOptimizer optimizer;

    public Backpropagation(AdamOptimizer optimizer) {
        Log.info("Initializing Backpropagation with AdamOptimizer.");
        this.optimizer = optimizer;
        Log.info("Backpropagation initialized.");
    }

    public void backpropagate(double[] encodedOutput, double[] predictedLabels, double[][] weights) {
        Log.info("Starting backpropagation.");
        Log.debug("  - encodedOutput length: " + encodedOutput.length);
        Log.debug("  - predictedLabels length: " + predictedLabels.length);
        Log.debug("  - weights dimensions: [" + weights.length + "x" + weights[0].length + "]");
        
        // Calcul des gradients pour les poids de la couche linéaire
        Log.trace("Computing gradients for linear layer weights.");
        double[] gradients = computeGradients(MatrixUtils.matrixToVector(weights), predictedLabels);
        Log.trace("Gradients computed. Number of gradients: " + gradients.length);

        // Mise à jour des poids et biais via la descente de gradient
        Log.trace("Updating weights and biases using gradient descent.");
        optimizer.updateWeights(MatrixUtils.matrixToVector(weights), gradients);
        Log.trace("Weights and biases updated.");
        
        Log.info("Backpropagation completed.");
    }

    private double[] computeGradients(double[] predictions, double[] labels) {
        Log.debug("Computing gradients.");
        Log.trace("  - predictions length: " + predictions.length);
        Log.trace("  - labels length: " + labels.length);
        double[] gradients = new double[predictions.length];
        for (int i = 0; i < predictions.length; i++) {
            gradients[i] = predictions[i] - labels[i]; // Calcul simple du gradient pour l'exemple
        }
        Log.debug("Gradients computed.");
        return gradients;
    }
}
