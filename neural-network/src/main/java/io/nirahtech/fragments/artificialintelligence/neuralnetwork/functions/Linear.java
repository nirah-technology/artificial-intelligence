package io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions;

/**
 * Classe représentant la fonction d'activation linéaire.
 * 
 * La fonction d'activation linéaire est l'une des fonctions les plus simples. Elle retourne simplement la valeur d'entrée sans
 * aucune transformation. C'est-à-dire que si l'entrée est \( x \), la sortie est également \( x \). Cette fonction est souvent
 * utilisée dans les modèles de régression ou dans les couches de sortie de certains réseaux de neurones.
 * 
 * La formule de la fonction d'activation linéaire est la suivante :
 * <pre>
 * Linear(x) = x
 * </pre>
 * 
 * Cette classe implémente l'interface {@link ActivationFunction} et fournit les méthodes nécessaires pour appliquer la fonction
 * et calculer sa dérivée.
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public class Linear implements ActivationFunction {

    /**
     * Constructeur par défaut de la classe {@code Linear}.
     * <p>
     * Ce constructeur initialise une nouvelle instance de la fonction d'activation Sigmoide (Linear).
     * Il n'y a pas de paramètres spécifiques à initialiser dans ce cas, car la fonction Linear ne nécessite pas de
     * paramètres d'initialisation.
     * </p>
     */
    public Linear() {
        // Aucun initialisation spécifique n'est nécessaire pour cette fonction d'activation.
    }

    /**
     * Applique la fonction d'activation linéaire sur la valeur d'entrée.
     * 
     * La fonction linéaire retourne simplement la valeur d'entrée sans transformation.
     * 
     * @param x La valeur d'entrée sur laquelle appliquer la fonction d'activation.
     * @return La même valeur que l'entrée, c'est-à-dire \( x \).
     * @throws ClassCastException Si l'objet passé en paramètre n'est pas un nombre (double).
     */
    @Override
    public double apply(Object x) {
        final double X = (double) x;
        return X;
    }

    /**
     * Calcule la dérivée de la fonction d'activation linéaire.
     * 
     * La dérivée d'une fonction linéaire est égale à 1, quelle que soit la valeur de l'entrée.
     * 
     * @param x La valeur d'entrée pour laquelle calculer la dérivée.
     * @return La dérivée de la fonction d'activation linéaire à l'entrée donnée, c'est-à-dire 1.
     */
    @Override
    public double derivate(double x) {
        return 1;
    }
}
