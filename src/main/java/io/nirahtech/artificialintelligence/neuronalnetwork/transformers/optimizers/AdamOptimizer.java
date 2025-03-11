package io.nirahtech.artificialintelligence.neuronalnetwork.transformers.optimizers;

public class AdamOptimizer implements Optimiazer {
    
    private double learningRate;
    private double beta1;
    private double beta2;
    private double epsilon;
    
    private double[] m; // Moment de premier ordre (moyenne des gradients)
    private double[] v; // Moment de second ordre (moyenne des carrés des gradients)
    private double beta1T;
    private double beta2T;
    
    public AdamOptimizer(double learningRate, double beta1, double beta2, double epsilon) {
        this.learningRate = learningRate;
        this.beta1 = beta1;
        this.beta2 = beta2;
        this.epsilon = epsilon;
        this.beta1T = 1.0;
        this.beta2T = 1.0;
    }

    public double getLearningRate() {
        return learningRate;
    }

    public void initialize(int numWeights) {
        m = new double[numWeights];
        v = new double[numWeights];
    }

    public void updateWeights(double[] weights, double[] gradients) {
        // Calcul de la mise à jour des poids avec Adam
        for (int i = 0; i < weights.length; i++) {
            // Mettre à jour les moments de premier et second ordre
            m[i] = beta1 * m[i] + (1 - beta1) * gradients[i];  // Moment de premier ordre
            v[i] = beta2 * v[i] + (1 - beta2) * gradients[i] * gradients[i];  // Moment de second ordre

            // Correction de biais
            double mHat = m[i] / (1 - beta1T);
            double vHat = v[i] / (1 - beta2T);

            // Mise à jour des poids
            weights[i] -= learningRate * mHat / (Math.sqrt(vHat) + epsilon);
        }

        // Mettre à jour les moments pour la prochaine itération
        beta1T *= beta1;
        beta2T *= beta2;
    }
}
