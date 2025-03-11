package io.nirahtech.artificialintelligence.neuronalnetwork.transformers.bert;

import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.optimizers.AdamOptimizer;
import io.nirahtech.artificialintelligence.utils.MatrixUtils;

public class Backpropagation {

    private final AdamOptimizer optimizer;

    public Backpropagation(AdamOptimizer optimizer) {
        this.optimizer = optimizer;
    }

    public void backpropagate(double[] encodedOutput, double[] predictedLabels, double[][] weights) {
        // Calcul des gradients pour les poids de la couche linéaire
        double[] gradients = computeGradients(MatrixUtils.matrixToVector(weights), predictedLabels);

        // Mise à jour des poids et biais via la descente de gradient
        optimizer.updateWeights(MatrixUtils.matrixToVector(weights), gradients);
    }

    private double[] computeGradients(double[] predictions, double[] labels) {
        double[] gradients = new double[predictions.length];
        for (int i = 0; i < predictions.length; i++) {
            gradients[i] = predictions[i] - labels[i]; // Calcul simple du gradient pour l'exemple
        }
        return gradients;
    }
}
