package io.nirahtech.artificialintelligence.neuronalnetwork.transformers;

import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.optimizers.AdamOptimizer;

public final class FineTuning {

    private final Transformer transformer;
    private final AdamOptimizer optimizer;
    private final double epsilon = 1e-8; // Pour la stabilité numérique

    public FineTuning(Transformer transformer, double learningRate, double beta1, double beta2, double epsilon) {
        this.transformer = transformer;
        this.optimizer = new AdamOptimizer(learningRate, beta1, beta2, epsilon);
    }

    public void fineTune(double[][] input, double[][] labels, int epochs, double[][] validationInput, double[][] validationLabels) {
        for (int epoch = 0; epoch < epochs; epoch++) {
            System.out.println("Epoch " + (epoch + 1));

            // Entraînement
            for (int i = 0; i < input.length; i++) {
                double[] encoded = transformer.encode(input[i]);
                double[] predicted = transformer.decode(encoded);

                // Calculer la perte (Cross-entropy, par exemple)
                double loss = computeLoss(predicted, labels[i]);

                // Calcul des gradients (simplifiés ici, mais à ajuster avec la rétropropagation)
                double[] gradients = computeGradients(predicted, labels[i]);

                // Mise à jour des poids avec Adam
                optimizer.updateWeights(encoded, gradients);

                // Affichage des informations de l'entraînement
                System.out.println("Loss: " + loss);
            }

            // Validation après chaque époque
            double validationLoss = validate(validationInput, validationLabels);
            System.out.println("Validation Loss: " + validationLoss);
        }
    }

    private double computeLoss(double[] predicted, double[] labels) {
        // Exemple de calcul de la perte cross-entropy
        double loss = 0;
        for (int i = 0; i < predicted.length; i++) {
            loss -= labels[i] * Math.log(predicted[i] + epsilon);  // Stabilisation avec epsilon
        }
        return loss;
    }

    private double[] computeGradients(double[] predicted, double[] labels) {
        // Gradient simplifié (pour l'erreur quadratique)
        double[] gradients = new double[predicted.length];
        for (int i = 0; i < predicted.length; i++) {
            gradients[i] = 2 * (predicted[i] - labels[i]); // Gradient pour l'erreur quadratique
        }
        return gradients;
    }

    private double validate(double[][] input, double[][] labels) {
        // Effectuer la validation sur les données de validation
        double totalLoss = 0;
        for (int i = 0; i < input.length; i++) {
            double[] encoded = transformer.encode(input[i]);
            double[] predicted = transformer.decode(encoded);
            totalLoss += computeLoss(predicted, labels[i]);
        }
        return totalLoss / input.length;
    }
}
