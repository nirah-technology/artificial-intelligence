package io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions;

/**
 * Classe représentant la fonction d'activation ReLU (Rectified Linear Unit).
 * 
 * La fonction ReLU est une des fonctions d'activation les plus populaires dans les réseaux de neurones. Elle transforme les
 * valeurs d'entrée en valeurs positives en renvoyant 0 pour toute entrée inférieure ou égale à zéro, et en renvoyant la valeur
 * d'entrée inchangée si elle est supérieure à zéro.
 * 
 * La formule de la fonction d'activation ReLU est la suivante :
 * <pre>
 * ReLU(x) = max(0, x)
 * </pre>
 * 
 * Cette classe implémente l'interface {@link ActivationFunction} et fournit les méthodes nécessaires pour appliquer la fonction
 * et calculer sa dérivée.
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public class ReLU implements ActivationFunction {


    /**
     * Constructeur par défaut de la classe {@code ReLU}.
     * <p>
     * Ce constructeur initialise une nouvelle instance de la fonction d'activation Sigmoide (ReLU).
     * Il n'y a pas de paramètres spécifiques à initialiser dans ce cas, car la fonction ReLU ne nécessite pas de
     * paramètres d'initialisation.
     * </p>
     */
    public ReLU() {
        // Aucun initialisation spécifique n'est nécessaire pour cette fonction d'activation.
    }

    /**
     * Applique la fonction d'activation ReLU sur la valeur d'entrée.
     * 
     * La fonction ReLU transforme les valeurs négatives en 0 et laisse les valeurs positives inchangées.
     * 
     * @param x La valeur d'entrée sur laquelle appliquer la fonction d'activation.
     * @return La valeur d'entrée transformée selon la fonction ReLU, c'est-à-dire 0 si l'entrée est négative, sinon la même entrée.
     * @throws ClassCastException Si l'objet passé en paramètre n'est pas un nombre (double).
     */
    @Override
    public double apply(Object x) {
        final double X = (double) x;
        return Math.max(0, X);
    }

    /**
     * Calcule la dérivée de la fonction d'activation ReLU.
     * 
     * La dérivée de la fonction ReLU est égale à 1 si l'entrée est positive et à 0 si l'entrée est négative ou nulle.
     * 
     * @param x La valeur d'entrée pour laquelle calculer la dérivée.
     * @return 1 si l'entrée est positive, sinon 0.
     */
    @Override
    public double derivate(double x) {
        return x > 0 ? 1 : 0;
    }
}
