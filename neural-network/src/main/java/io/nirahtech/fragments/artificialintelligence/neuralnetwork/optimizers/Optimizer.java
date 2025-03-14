package io.nirahtech.fragments.artificialintelligence.neuralnetwork.optimizers;

/**
 * Interface représentant un optimiseur utilisé pour ajuster les poids d'un modèle de réseau de neurones.
 * <p>
 * Cette interface définit la méthode {@code optimize} que chaque implémentation d'optimiseur doit fournir.
 * Un optimiseur ajuste les poids du modèle de manière à minimiser la fonction de coût en utilisant les gradients
 * calculés lors de la rétropropagation. Différents optimisateurs peuvent être utilisés, comme le gradient stochastique
 * (SGD), Adam, RMSprop, Momentum, etc.
 * </p>
 */
public interface Optimizer {
    
    /**
     * Initialise l'optimiseur en fonction du nombre de poids du modèle.
     * <p>
     * Cette méthode prépare l'optimiseur pour une utilisation, notamment en initialisant les variables internes
     * nécessaires à l'optimisation des poids. Elle peut, par exemple, allouer des tableaux pour stocker des informations
     * telles que les moments ou les vitesses, selon l'algorithme d'optimisation.
     * </p>
     *
     * @param numWeights Le nombre de poids du réseau de neurones à optimiser.
     */
    void initialize(int numWeights);

    /**
     * Obtient le taux d'apprentissage de l'optimiseur.
     *
     * @return Le taux d'apprentissage actuel.
     */
    double getLearningRate();

    /**
     * Optimise les poids du réseau de neurones en fonction des gradients fournis.
     * <p>
     * Cette méthode applique l'algorithme d'optimisation spécifique (comme Adam, Momentum, etc.)
     * pour mettre à jour les poids du modèle en fonction des gradients calculés pendant la rétropropagation.
     * </p>
     *
     * @param weights Les poids du réseau de neurones à optimiser.
     * @param gradients Les gradients des poids calculés lors de la rétropropagation.
     */
    void optimize(double[] weights, double[] gradients);
}
