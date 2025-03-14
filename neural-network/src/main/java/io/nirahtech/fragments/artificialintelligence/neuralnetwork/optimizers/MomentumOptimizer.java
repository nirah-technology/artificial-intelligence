package io.nirahtech.fragments.artificialintelligence.neuralnetwork.optimizers;

/**
 * Implémentation de l'optimiseur avec Momentum.
 * <p>
 * L'optimiseur Momentum est une extension de la descente de gradient classique qui introduit
 * un terme de "mémoire" pour les mises à jour des poids. Ce terme permet de conserver une
 * certaine inertie dans les mises à jour, ce qui accélère la convergence en réduisant les oscillations
 * et en améliorant la performance dans des paysages de fonctions de coût complexes.
 * </p>
 * Cette classe implémente l'optimiseur Momentum en ajustant les poids du réseau neuronal
 * en fonction de la vitesse calculée à partir des gradients précédents.
 */
public class MomentumOptimizer extends AbstractOptimizer {
    
    /** Le facteur de momentum qui contrôle l'importance de la vitesse passée */
    private double momentum;

    /** La vitesse des poids, utilisée pour mémoriser les gradients précédents */
    private double[] velocity;

    /**
     * Constructeur de l'optimiseur Momentum.
     * <p>
     * Ce constructeur initialise l'optimiseur avec les paramètres donnés pour le taux d'apprentissage
     * et le facteur de momentum.
     * </p>
     *
     * @param learningRate Le taux d'apprentissage utilisé par l'optimiseur.
     * @param momentum Le facteur de momentum qui détermine l'importance de la vitesse passée.
     */
    public MomentumOptimizer(double learningRate, double momentum) {
        super();
        this.learningRate = learningRate;
        this.momentum = momentum;
    }

    /**
     * Initialise la vitesse pour l'optimiseur en fonction du nombre de poids à gérer.
     * <p>
     * Cette méthode est appelée pour initialiser le tableau de la vitesse, utilisé pour stocker
     * l'inertie des gradients passés, afin de l'utiliser lors des mises à jour suivantes.
     * </p>
     *
     * @param numWeights Le nombre de poids à gérer, utilisé pour initialiser la taille de la vitesse.
     */
    @Override
    public void initialize(int numWeights) {
        velocity = new double[numWeights];
    }

    /**
     * Met à jour les poids du réseau neuronal en fonction des gradients fournis.
     * <p>
     * Cette méthode effectue la mise à jour des poids en appliquant l'algorithme de momentum.
     * La vitesse des poids est mise à jour en fonction des gradients et du terme de momentum.
     * Ensuite, les poids sont ajustés en fonction de la vitesse calculée.
     * </p>
     *
     * @param weights Les poids du réseau de neurones à mettre à jour.
     * @param gradients Les gradients des poids calculés lors de la rétropropagation.
     */
    public void updateWeights(double[] weights, double[] gradients) {
        if (velocity == null) {
            throw new IllegalStateException("La méthode initialize() doit être appelée avant la mise à jour des poids.");
        }   
        if (weights.length != gradients.length) {
            throw new IllegalArgumentException("Les tailles des poids et des gradients ne correspondent pas.");
        }
     
        // Mettre à jour la vitesse avec l'intégration du terme de momentum
        for (int i = 0; i < weights.length; i++) {
            // Calcul de la nouvelle vitesse en intégrant l'effet du momentum
            velocity[i] = momentum * velocity[i] + gradients[i];

            // Mise à jour des poids avec la vitesse
            weights[i] -= learningRate * velocity[i];
        }
    }

    @Override
    public void optimize(double[] weights, double[] gradients) {
        this.updateWeights(weights, gradients);
    }
}
