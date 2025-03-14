package io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions;

/**
 * Classe représentant la fonction d'activation Tangente hyperbolique (Tanh).
 * 
 * La fonction Tanh est une fonction mathématique utilisée comme fonction d'activation dans les réseaux de neurones.
 * Elle transforme les valeurs d'entrée en un intervalle de valeurs comprises entre -1 et 1, ce qui peut être utile dans certains
 * types de réseaux de neurones où une sortie centrée sur zéro est bénéfique pour l'entraînement.
 * 
 * La formule de la fonction d'activation Tangente hyperbolique (Tanh) est la suivante :
 * <pre>
 * Tanh(x) = (exp(x) - exp(-x)) / (exp(x) + exp(-x))
 * </pre>
 * 
 * Cette classe implémente l'interface {@link ActivationFunction} et fournit les méthodes nécessaires pour appliquer la fonction
 * et calculer sa dérivée.
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public class Tanh implements ActivationFunction {

    /**
     * Constructeur par défaut de la classe {@code Tanh}.
     * <p>
     * Ce constructeur initialise une nouvelle instance de la fonction d'activation Tangente hyperbolique (Tanh).
     * Il n'y a pas de paramètres spécifiques à initialiser dans ce cas, car la fonction Tanh ne nécessite pas de
     * paramètres d'initialisation.
     * </p>
     */
    public Tanh() {
        // Aucun initialisation spécifique n'est nécessaire pour cette fonction d'activation.
    }

    /**
     * Applique la fonction d'activation Tangente hyperbolique (Tanh) sur la valeur d'entrée.
     * 
     * La fonction Tanh transforme les valeurs d'entrée en un intervalle compris entre -1 et 1.
     * Elle est souvent utilisée dans les réseaux de neurones pour les couches cachées, notamment pour les réseaux récurrents
     * où une sortie centrée autour de zéro est plus favorable.
     * 
     * @param x La valeur d'entrée sur laquelle appliquer la fonction d'activation.
     * @return La valeur transformée selon la fonction Tanh.
     * @throws ClassCastException Si l'objet passé en paramètre n'est pas un nombre (double).
     */
    @Override
    public double apply(Object x) {
        final double X = (double) x;
        return Math.tanh(X);
    }

    /**
     * Calcule la dérivée de la fonction d'activation Tangente hyperbolique (Tanh).
     * 
     * La dérivée de la fonction Tanh est calculée à partir de la sortie de la fonction Tanh elle-même. 
     * Elle est donnée par la formule suivante :
     * <pre>
     * Tanh'(x) = 1 - (Tanh(x) * Tanh(x))
     * </pre>
     * 
     * @param x La valeur d'entrée pour laquelle calculer la dérivée.
     * @return La dérivée de la fonction Tanh pour l'entrée donnée.
     */
    @Override
    public double derivate(double x) {
        final double tanh = Math.tanh(x);
        return 1 - (tanh * tanh);
    }
}
