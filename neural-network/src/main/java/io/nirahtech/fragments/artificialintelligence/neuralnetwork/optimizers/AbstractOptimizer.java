package io.nirahtech.fragments.artificialintelligence.neuralnetwork.optimizers;

/**
 * Classe abstraite servant de base pour les implémentations d'optimiseurs.
 * <p>
 * Cette classe abstraite fournit une implémentation commune pour les optimiseurs, en particulier le 
 * taux d'apprentissage utilisé pour ajuster les poids du modèle. Elle implémente l'interface {@link Optimizer},
 * fournissant la méthode {@code getLearningRate} qui permet d'obtenir le taux d'apprentissage.
 * Les classes concrètes qui étendent cette classe doivent implémenter la méthode {@code optimize} pour
 * définir l'algorithme spécifique d'optimisation.
 * </p>
 */
public abstract class AbstractOptimizer implements Optimizer {

    /** Le taux d'apprentissage utilisé par l'optimiseur */
    protected double learningRate;

    /**
     * Constructeur par défaut pour la classe {@link AbstractOptimizer}.
     * <p>
     * Ce constructeur initialise le taux d'apprentissage à une valeur par défaut de 0.01.
     * </p>
     */
    public AbstractOptimizer() {
        this.learningRate = 0.01; // Valeur par défaut du taux d'apprentissage
    }

    /**
     * Obtient le taux d'apprentissage de l'optimiseur.
     * <p>
     * Cette méthode renvoie le taux d'apprentissage actuellement utilisé par l'optimiseur.
     * Le taux d'apprentissage est un paramètre clé dans le processus d'optimisation, car il détermine
     * l'ampleur des ajustements effectués sur les poids du modèle à chaque itération.
     * </p>
     *
     * @return Le taux d'apprentissage actuel.
     */
    @Override
    public final double getLearningRate() {
        return this.learningRate;
    }
}
