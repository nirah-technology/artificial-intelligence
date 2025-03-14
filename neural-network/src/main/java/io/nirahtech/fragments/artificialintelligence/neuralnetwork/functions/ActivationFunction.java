package io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions;

import java.io.Serializable;

/**
 * Interface représentant une fonction d'activation pour un réseau de neurones.
 * 
 * Une fonction d'activation prend en entrée une valeur ou un vecteur de valeurs et retourne une valeur transformée.
 * Cette transformation est utilisée dans les réseaux de neurones pour introduire des non-linéarités, permettant ainsi au modèle de mieux s'adapter à des problèmes complexes.
 * 
 * Cette interface définit deux méthodes principales :
 * 1. {@link #apply(Object)} : Applique la fonction d'activation sur une entrée donnée.
 * 2. {@link #derivate(double)} : Calcule la dérivée de la fonction d'activation pour une valeur donnée.
 * 
 * Chaque fonction d'activation concrète (comme {@link Softmax}, {@link Sigmoid}, etc.) implémentera cette interface en fournissant une logique spécifique
 * pour le calcul de l'activation et de sa dérivée.
 * 
 * La méthode {@link #apply(Object)} peut accepter soit une valeur scalaire (un nombre unique) soit un vecteur (tableau de nombres). La méthode
 * {@link #derivate(double)} calcule la dérivée pour une valeur scalaire, mais certaines fonctions d'activation peuvent nécessiter une approche différente
 * (comme la matrice jacobienne dans le cas de Softmax).
 * 
 * L'interface implémente {@link Serializable} pour permettre la sérialisation des objets, ce qui est essentiel pour la persistance et la
 * transmission des modèles de réseaux de neurones.
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public interface ActivationFunction extends Serializable {

    /**
     * Applique la fonction d'activation sur une entrée donnée.
     * 
     * Cette méthode permet d'appliquer une fonction d'activation sur une entrée, qu'il s'agisse d'une valeur scalaire ou d'un vecteur de valeurs.
     * Le résultat est une valeur transformée selon la fonction d'activation.
     * 
     * @param x L'entrée de la fonction d'activation, qui peut être un nombre (scalaire) ou un tableau de nombres (vecteur).
     * @return Le résultat de l'application de la fonction d'activation sur l'entrée.
     * @throws IllegalArgumentException Si l'entrée n'est ni un nombre ni un tableau de nombres.
     */
    double apply(final Object x);

    /**
     * Calcule la dérivée de la fonction d'activation pour une valeur donnée.
     * 
     * Cette méthode permet de calculer la dérivée de la fonction d'activation pour une valeur scalaire. Elle est utilisée dans l'algorithme de rétropropagation
     * des réseaux de neurones pour ajuster les poids en fonction de l'erreur.
     * 
     * @param x La valeur pour laquelle la dérivée de la fonction d'activation doit être calculée.
     * @return La dérivée de la fonction d'activation à la valeur donnée.
     * @throws UnsupportedOperationException Si la dérivée ne peut pas être calculée pour cette fonction d'activation (exemple : pour Softmax, qui nécessite un vecteur complet).
     */
    double derivate(final double x);
}
