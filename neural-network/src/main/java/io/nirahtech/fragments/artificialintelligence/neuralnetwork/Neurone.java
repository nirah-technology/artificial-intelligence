package io.nirahtech.fragments.artificialintelligence.neuralnetwork;

import java.io.Serializable;
import java.util.Objects;
import java.util.Optional;
import java.util.logging.Logger;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.ActivationFunction;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.ActivationFunctions;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.Softmax;

/**
 * Représente un neurone dans un réseau de neurones.
 * 
 * Un neurone est l'élément de base d'un réseau de neurones artificiels. Il
 * reçoit des entrées, les transforme
 * à l'aide d'une fonction d'activation et produit une sortie. Ce neurone
 * utilise un mécanisme d'apprentissage
 * en ajustant ses poids en fonction de l'erreur du réseau.
 * 
 * Un neurone est constitué des éléments suivants :
 * - Un nombre d'entrées définissant sa taille d'entrée.
 * - Des poids associés à chaque entrée, ainsi qu'un biais.
 * - Une fonction d'activation qui transforme la somme des entrées pondérées.
 * - Un mécanisme pour calculer et ajuster les erreurs (delta) pendant
 * l'apprentissage.
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public final class Neurone implements Serializable {
    private static final Logger LOGGER = Logger.getLogger(Neurone.class.getName());

    /**
     * Taille des entrées du neurone.
     */
    private final int inputSize;

    /**
     * Tableau contenant les poids du neurone (y compris le biais à l'indice 0).
     */
    private final double[] weights;

    /**
     * Fonction d'activation du neurone.
     */
    private final ActivationFunction activationFunction;

    /**
     * Dernière somme calculée (somme pondérée des entrées).
     */
    private double lastSum;

    /**
     * Sortie du neurone après activation.
     */
    double output;

    /**
     * Delta utilisé pour la rétropropagation des erreurs.
     */
    private double delta;

    /**
     * Dernières entrées reçues par le neurone.
     */
    private double[] lastInputs;

    /**
     * Dernière sortie de la fonction d'activation (important pour Softmax).
     */
    private double[] lastOutputs;

    /**
     * Index du neurone dans sa couche (utile pour Softmax).
     */
    private int index;

    /**
     * Constructeur privé pour initialiser un neurone avec une taille d'entrée et
     * une fonction d'activation.
     * 
     * @param inputSize          Taille des entrées du neurone.
     * @param activationFunction Fonction d'activation à utiliser.
     */
    private Neurone(final int inputSize, final ActivationFunction activationFunction) {
        this.inputSize = inputSize;
        this.output = Double.NaN;
        this.weights = new double[inputSize + 1]; // +1 pour le biais
        for (int i = 0; i < weights.length; i++) {
            this.weights[i] = Math.random() * 2.0D - 1.0D;
        }
        this.activationFunction = activationFunction;
        this.lastInputs = new double[inputSize];
        this.index = -1;
    }

    /**
     * Constructeur privé pour initialiser un neurone avec une taille d'entrée et la
     * fonction d'activation SIGMOID par défaut.
     * 
     * @param inputSize Taille des entrées du neurone.
     */
    private Neurone(final int inputSize) {
        this(inputSize, ActivationFunctions.SIGMOID.getFunction());
    }

    /**
     * Récupère la fonction d'activation du neurone.
     * 
     * @return L'option contenant la fonction d'activation, ou vide si aucune
     *         fonction d'activation n'est définie.
     */
    public Optional<ActivationFunction> getActivationFunction() {
        return Optional.ofNullable(activationFunction);
    }

    /**
     * Récupère les poids du neurone.
     * 
     * @return Tableau des poids du neurone.
     */
    public double[] getWeights() {
        return weights;
    }

    /**
     * Récupère un poids spécifique du neurone.
     * 
     * @param index L'indice du poids à récupérer.
     * @return Le poids à l'indice spécifié.
     */
    public double getWeight(int index) {
        return this.weights[index];
    }

    /**
     * Définit un poids spécifique pour le neurone.
     * 
     * @param index  L'indice du poids à modifier.
     * @param weight La nouvelle valeur du poids.
     */
    public void setWeight(final int index, final double weight) {
        this.weights[index] = weight;
    }

    /**
     * Récupère la dernière somme calculée par le neurone (somme pondérée des
     * entrées).
     * 
     * @return La dernière somme.
     */
    public double getLastSum() {
        return lastSum;
    }

    /**
     * Récupère la sortie du neurone.
     * 
     * @return La sortie du neurone après activation.
     */
    public double getOutput() {
        return output;
    }

    /**
     * Récupère le delta utilisé pour la rétropropagation des erreurs.
     * 
     * @return Le delta.
     */
    public double getDelta() {
        return delta;
    }

    /**
     * Définit le delta pour le neurone, utilisé dans la rétropropagation des
     * erreurs.
     * 
     * @param delta La valeur du delta à définir.
     */
    public void setDelta(double delta) {
        this.delta = delta;
    }

    /**
     * Récupère les dernières entrées reçues par le neurone.
     * 
     * @return Tableau des dernières entrées.
     */
    public double[] getLastInputs() {
        return lastInputs;
    }

    /**
     * Active le neurone en fonction des entrées données, effectue le calcul de la
     * somme pondérée,
     * applique la fonction d'activation et retourne la sortie du neurone.
     * 
     * @param inputs Entrées du neurone.
     * @return La sortie du neurone après application de la fonction d'activation.
     * @throws IllegalArgumentException Si le nombre d'entrées ne correspond pas à
     *                                  la taille d'entrée du neurone.
     */
    public double activate(final double[] inputs) {
        Objects.requireNonNull(inputs);
        if (inputs.length != this.inputSize) {
            LOGGER.severe("Le nombre d'entrées doit correspondre à la taille d'entrée du neurone." + this.inputSize);
            LOGGER.severe("Nombre d'entrées du neuronne: " + this.inputSize);
            LOGGER.severe("Taille de la donnée d'entrée: " + inputs.length);
            throw new IllegalArgumentException(
                    "Le nombre d'entrées doit correspondre à la taille d'entrée du neurone.");
        }

        // Sauvegarde des entrées pour l'apprentissage
        System.arraycopy(inputs, 0, this.lastInputs, 0, inputs.length);

        // Calcul de la somme pondérée
        double sum = this.weights[0]; // Le poids à l'index 0 est le biais
        for (int i = 0; i < inputs.length; i++) {
            sum += inputs[i] * this.weights[i + 1];
        }

        this.lastSum = sum;
        if (Objects.nonNull(this.activationFunction)) {
            // On ne fait plus le apply ici car Softmax est appliqué à la couche
            if (!(this.activationFunction instanceof Softmax)) {
                this.output = this.activationFunction.apply(sum);
            } else {
                this.output = sum; // On stocke la somme pour Softmax, qui sera appliqué plus tard
            }
        } else {
            this.output = sum;
        }

        return this.output;
    }

    /**
     * Calcule le delta (erreur de propagation) du neurone en fonction de l'erreur
     * reçue.
     * 
     * @param erreur Erreur à rétropropager.
     */
    public void calculerDelta(double erreur) {
        if (Objects.nonNull(this.activationFunction)) {
            // Si la fonction d'activation est présente, on utilise sa dérivée
            if (this.activationFunction instanceof Softmax) {
                this.delta = erreur;

            } else {
                this.delta = erreur * this.activationFunction.derivate(this.lastSum);
            }
        } else {
            // Si pas de fonction d'activation, pas de non-linéarité, donc delta = erreur
            this.delta = erreur;
        }
    }

    /**
     * Ajuste les poids du neurone en fonction du taux d'apprentissage et du delta
     * calculé.
     * 
     * @param tauxApprentissage Taux d'apprentissage utilisé pour ajuster les poids.
     */
    public void adjustWeights(double tauxApprentissage) {
        // Ajuster le biais (weights[0])
        this.weights[0] += tauxApprentissage * this.delta;

        // Ajuster les autres poids
        for (int i = 0; i < this.inputSize; i++) {
            this.weights[i + 1] += tauxApprentissage * this.delta * this.lastInputs[i];
        }
    }

    /**
     * Réinitialise le neurone (sortie, somme et delta) à leurs valeurs initiales.
     */
    public void clear() {
        this.output = Double.NaN;
        this.lastSum = 0;
        this.delta = 0;
    }


    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    /**
     * Crée un neurone avec la taille d'entrée spécifiée et la fonction d'activation
     * par défaut (SIGMOID).
     * 
     * @param inputSize Taille des entrées du neurone.
     * @return Une instance de neurone.
     */
    public static Neurone of(final int inputSize) {
        return new Neurone(inputSize);
    }

    /**
     * Crée un neurone avec la taille d'entrée spécifiée et une fonction
     * d'activation personnalisée.
     * 
     * @param inputSize          Taille des entrées du neurone.
     * @param activationFunction Fonction d'activation personnalisée.
     * @return Une instance de neurone.
     */
    public static Neurone of(final int inputSize, final ActivationFunction activationFunction) {
        return new Neurone(inputSize, activationFunction);
    }
}
