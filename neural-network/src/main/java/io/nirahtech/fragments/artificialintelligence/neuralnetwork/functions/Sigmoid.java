package io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions;

/**
 * Classe représentant la fonction d'activation Sigmoïde.
 * 
 * La fonction Sigmoïde est une fonction mathématique couramment utilisée comme fonction d'activation dans les réseaux de neurones.
 * Elle transforme les valeurs d'entrée sur un intervalle [0, 1], ce qui est utile dans des cas comme la classification binaire
 * où les sorties doivent être interprétées comme des probabilités.
 * 
 * La formule de la fonction d'activation Sigmoïde est la suivante :
 * <pre>
 * Sigmoïde(x) = 1 / (1 + exp(-x))
 * </pre>
 * 
 * Cette classe implémente l'interface {@link ActivationFunction} et fournit les méthodes nécessaires pour appliquer la fonction
 * et calculer sa dérivée.
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public class Sigmoid implements ActivationFunction {


    /**
     * Constructeur par défaut de la classe {@code Sigmoid}.
     * <p>
     * Ce constructeur initialise une nouvelle instance de la fonction d'activation Sigmoide (Sigmoid).
     * Il n'y a pas de paramètres spécifiques à initialiser dans ce cas, car la fonction Sigmoid ne nécessite pas de
     * paramètres d'initialisation.
     * </p>
     */
    public Sigmoid() {
        // Aucun initialisation spécifique n'est nécessaire pour cette fonction d'activation.
    }

    /**
     * Applique la fonction d'activation Sigmoïde sur la valeur d'entrée.
     * 
     * La fonction Sigmoïde transforme les valeurs d'entrée en un intervalle [0, 1].
     * Elle est souvent utilisée pour les problèmes de classification binaire ou pour la normalisation des sorties.
     * 
     * @param x La valeur d'entrée sur laquelle appliquer la fonction d'activation.
     * @return La valeur transformée selon la fonction Sigmoïde.
     * @throws ClassCastException Si l'objet passé en paramètre n'est pas un nombre (double).
     */
    @Override
    public double apply(Object x) {
        final double X = (double) x;
        return 1 / (1 + Math.exp(-X));
    }

    /**
     * Calcule la dérivée de la fonction d'activation Sigmoïde.
     * 
     * La dérivée de la fonction Sigmoïde est calculée à partir de la sortie de la fonction Sigmoïde elle-même. 
     * Elle est donnée par la formule suivante :
     * <pre>
     * Sigmoïde'(x) = Sigmoïde(x) * (1 - Sigmoïde(x))
     * </pre>
     * 
     * @param x La valeur d'entrée pour laquelle calculer la dérivée.
     * @return La dérivée de la fonction Sigmoïde pour l'entrée donnée.
     */
    @Override
    public double derivate(double x) {
        final double sigmoid = this.apply(x);
        return sigmoid * (1 - sigmoid);
    }
}
