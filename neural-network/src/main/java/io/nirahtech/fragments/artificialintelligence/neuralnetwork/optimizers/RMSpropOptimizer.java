package io.nirahtech.fragments.artificialintelligence.neuralnetwork.optimizers;

/**
 * Implémentation de l'optimiseur RMSprop (Root Mean Square Propagation).
 * <p>
 * RMSprop est un algorithme d'optimisation adapté aux problèmes où le gradient peut être bruyant,
 * en ajustant le taux d'apprentissage pour chaque poids du réseau de neurones en fonction de la moyenne
 * mobile des carrés des gradients passés.
 * </p>
 * Cette classe permet de mettre à jour les poids d'un réseau neuronal en utilisant l'optimiseur RMSprop.
 */
public class RMSpropOptimizer extends AbstractOptimizer {
    
    /** Le facteur de lissage utilisé pour la moyenne mobile des carrés des gradients */
    private double rho;

    /** Un petit nombre ajouté pour éviter la division par zéro */
    private double epsilon;

    /** Le cache contenant la moyenne mobile des carrés des gradients */
    private double[] cache;

    /**
     * Constructeur de l'optimiseur RMSprop.
     * <p>
     * Ce constructeur initialise un optimiseur avec les paramètres donnés pour le taux d'apprentissage,
     * le facteur de lissage (rho) et la valeur epsilon pour éviter la division par zéro.
     * </p>
     *
     * @param learningRate Le taux d'apprentissage de l'optimiseur.
     * @param rho Le facteur de lissage pour la moyenne mobile des carrés des gradients.
     * @param epsilon Un petit nombre ajouté pour éviter la division par zéro dans les calculs.
     */
    public RMSpropOptimizer(double learningRate, double rho, double epsilon) {
        super();
        if (learningRate <= 0) {
            throw new IllegalArgumentException("Le taux d'apprentissage doit être positif.");
        }
        if (rho <= 0 || rho >= 1) {
            throw new IllegalArgumentException("Le facteur de lissage (rho) doit être compris entre 0 et 1.");
        }
        if (epsilon <= 0) {
            throw new IllegalArgumentException("Epsilon doit être un petit nombre positif.");
        }
        this.learningRate = learningRate;
        this.rho = rho;
        this.epsilon = epsilon;
    }

    /**
     * Initialise le cache pour l'optimiseur en fonction du nombre de poids à gérer.
     * <p>
     * Cette méthode est appelée pour initialiser le tableau du cache qui stocke les valeurs
     * de la moyenne mobile des carrés des gradients pour chaque poids.
     * </p>
     *
     * @param numWeights Le nombre de poids à gérer, utilisé pour initialiser la taille du cache.
     */
    @Override
    public void initialize(int numWeights) {
        cache = new double[numWeights];
    }

    /**
     * Met à jour les poids du réseau neuronal en fonction des gradients fournis.
     * <p>
     * Cette méthode effectue la mise à jour des poids en appliquant l'algorithme RMSprop. Elle met à jour
     * le cache avec la moyenne mobile des carrés des gradients et ajuste les poids en fonction de celui-ci.
     * </p>
     *
     * @param weights Les poids du réseau de neurones à mettre à jour.
     * @param gradients Les gradients des poids calculés lors de la rétropropagation.
     */
    public void updateWeights(double[] weights, double[] gradients) {
        if (cache == null) {
            throw new IllegalStateException("La méthode initialize() doit être appelée avant la mise à jour des poids.");
        }
        if (weights.length != gradients.length) {
            throw new IllegalArgumentException("Les tailles des poids et des gradients ne correspondent pas.");
        }
    
        // Mettre à jour le cache avec la moyenne mobile des carrés des gradients
        for (int i = 0; i < weights.length; i++) {
            cache[i] = rho * cache[i] + (1 - rho) * gradients[i] * gradients[i];

            // Mise à jour des poids avec la règle RMSprop
            weights[i] -= learningRate * gradients[i] / (Math.sqrt(cache[i]) + epsilon);
        }
    }


    @Override
    public void optimize(double[] weights, double[] gradients) {
        this.updateWeights(weights, gradients);
    }
}
