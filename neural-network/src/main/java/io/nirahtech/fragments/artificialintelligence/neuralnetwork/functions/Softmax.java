package io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions;

import java.util.Arrays;

/**
 * Implémentation de la fonction d'activation **Softmax**.
 * <p>
 * La fonction Softmax est utilisée pour convertir un vecteur de valeurs en une distribution de probabilité.
 * Elle prend en entrée un tableau de valeurs réelles et renvoie un vecteur de valeurs dans l'intervalle [0, 1] 
 * dont la somme est égale à 1. Elle est couramment utilisée dans les réseaux de neurones pour la classification 
 * multiclasses, car elle permet de normaliser les sorties d'un modèle en une distribution de probabilité.
 * </p>
 * 
 * <p>
 * Contrairement aux autres fonctions d'activation qui s'appliquent à des valeurs scalaires, Softmax fonctionne sur 
 * des vecteurs et renvoie une probabilité pour chaque élément du vecteur en fonction de sa valeur relative aux autres éléments.
 * </p>
 * 
 * <p>
 * Si un seul scalaire est passé en entrée, cette fonction renverra simplement 1.0, car il n'y a pas d'autres valeurs 
 * avec lesquelles le scalaire pourrait être comparé pour générer une distribution de probabilité.
 * </p>
 * 
 * @author VotreNom
 * @version 1.0
 */
public class Softmax implements ActivationFunction {

    /**
     * ID de version pour la sérialisation.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Constructeur par défaut de la classe {@code Softmax}.
     * <p>
     * Ce constructeur initialise une nouvelle instance de la fonction d'activation Pas (Softmax).
     * Il n'y a pas de paramètres spécifiques à initialiser dans ce cas, car la fonction Softmax ne nécessite pas de
     * paramètres d'initialisation.
     * </p>
     */
    public Softmax() {
        // Aucun initialisation spécifique n'est nécessaire pour cette fonction d'activation.
    }

    /**
     * Applique la fonction Softmax à un objet donné (un scalaire ou un tableau de valeurs).
     * <p>
     * Si l'entrée est un scalaire (valeur unique), la fonction renvoie 1.0, ce qui est une conséquence du fait 
     * qu'il n'y a pas d'autres valeurs à comparer. Si l'entrée est un tableau de nombres, la fonction applique
     * la Softmax à chaque élément du tableau et retourne le résultat pour l'élément à l'index 0.
     * </p>
     * 
     * @param x L'entrée sur laquelle la fonction Softmax doit être appliquée. Cela peut être :
     *          - Un scalaire (type `Number`), auquel cas la fonction renverra 1.0.
     *          - Un tableau de valeurs numériques (type `double[]` ou `Number[]`), auquel cas la fonction
     *            renverra la probabilité associée à l'élément à l'index 0.
     * @return La valeur après application de la fonction Softmax, ou 1.0 pour un scalaire.
     * @throws IllegalArgumentException Si l'entrée n'est ni un scalaire, ni un tableau de nombres.
     */
    @Override
    public double apply(final Object x) {
        // Si l'entrée est un scalaire
        if (x instanceof Number) {
            return 1.0; // Pour un scalaire, la probabilité est simplement 1.0
        }

        // Si l'entrée est un tableau de doubles
        if (x instanceof double[]) {
            double[] input = (double[]) x;
            return applySoftmax(input, 0); // Appliquer Softmax et retourner la valeur pour l'index 0
        }

        // Si l'entrée est un tableau de Number
        if (x instanceof Number[]) {
            Number[] numbers = (Number[]) x;
            double[] input = Arrays.stream(numbers).mapToDouble(Number::doubleValue).toArray();
            return applySoftmax(input, 0); // Appliquer Softmax et retourner la valeur pour l'index 0
        }

        throw new IllegalArgumentException("L'entrée doit être un scalaire ou un tableau de nombres pour la fonction Softmax.");
    }

    /**
     * Applique la fonction Softmax à un tableau de valeurs à un index spécifique.
     * <p>
     * La fonction Softmax est calculée comme suit :
     * </p>
     * 
     * <pre>
     *      Softmax(x_i) = exp(x_i - max(x)) / somme(exp(x_j - max(x)) pour tout j)
     * </pre>
     * 
     * @param input Tableau de valeurs sur lesquelles appliquer la fonction Softmax.
     * @param index Index de l'élément pour lequel la fonction Softmax doit être retournée.
     * @return La valeur Softmax pour l'élément spécifié dans le tableau d'entrée.
     */
    private double applySoftmax(double[] input, int index) {
        // Trouver la valeur maximale pour la stabilité numérique
        double max = Arrays.stream(input).max().orElse(0);

        // Calculer la somme des exponentielles
        double sumExp = 0.0;
        for (double val : input) {
            sumExp += Math.exp(val - max);
        }

        // Retourner la valeur Softmax pour l'index spécifié
        return Math.exp(input[index] - max) / sumExp;
    }

    /**
     * Applique la fonction Softmax à un tableau entier de valeurs.
     * <p>
     * Cette méthode retourne un tableau de résultats Softmax pour chaque élément d'entrée.
     * </p>
     * 
     * @param input Tableau de valeurs sur lesquelles appliquer la fonction Softmax.
     * @return Tableau contenant les valeurs Softmax calculées pour chaque élément du tableau d'entrée.
     */
    public double[] applyToArray(double[] input) {
        // Trouver la valeur maximale pour la stabilité numérique
        double max = Arrays.stream(input).max().orElse(0);

        // Calculer exp(x - max) pour chaque x dans l'entrée
        double[] expValues = new double[input.length];
        double sumExp = 0.0;

        for (int i = 0; i < input.length; i++) {
            expValues[i] = Math.exp(input[i] - max);
            sumExp += expValues[i];
        }

        // Normaliser par la somme des exponentielles
        double[] output = new double[input.length];
        for (int i = 0; i < input.length; i++) {
            output[i] = expValues[i] / sumExp;
        }

        return output;
    }

    /**
     * La dérivée de la fonction Softmax ne peut pas être calculée pour un scalaire. 
     * La dérivée de la fonction Softmax est une matrice Jacobienne, qui nécessite l'ensemble 
     * du vecteur d'entrée pour être calculée correctement.
     * 
     * @param x La valeur d'entrée pour laquelle la dérivée est demandée.
     * @return Une exception est levée car la dérivée ne peut pas être calculée pour un seul scalaire.
     * @throws UnsupportedOperationException Si cette méthode est appelée pour un scalaire.
     */
    @Override
    public double derivate(final double x) {
        // La dérivée de Softmax est une matrice Jacobienne et ne peut pas être calculée pour un scalaire
        throw new UnsupportedOperationException(
            "La dérivée de Softmax ne peut pas être calculée pour une valeur scalaire. " +
            "La dérivée de Softmax est une matrice Jacobienne qui nécessite le vecteur complet en entrée."
        );
    }

    /**
     * Calcule la matrice Jacobienne de la fonction Softmax.
     * <p>
     * La dérivée de Softmax à chaque point dépend de toutes les valeurs d'entrée.
     * La matrice Jacobienne contient les dérivées partielles de la fonction Softmax pour chaque paire d'éléments.
     * </p>
     * 
     * @param softmaxOutput Le vecteur de sortie de la fonction Softmax pour lequel la matrice Jacobienne doit être calculée.
     * @return La matrice Jacobienne des dérivées de la fonction Softmax.
     */
    public double[][] jacobian(double[] softmaxOutput) {
        int n = softmaxOutput.length;
        double[][] jacobian = new double[n][n];

        // Calcul des éléments de la matrice Jacobienne
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    jacobian[i][j] = softmaxOutput[i] * (1 - softmaxOutput[i]); // Dérivée partielle pour i == j
                } else {
                    jacobian[i][j] = -softmaxOutput[i] * softmaxOutput[j]; // Dérivée croisée pour i != j
                }
            }
        }

        return jacobian;
    }
}
