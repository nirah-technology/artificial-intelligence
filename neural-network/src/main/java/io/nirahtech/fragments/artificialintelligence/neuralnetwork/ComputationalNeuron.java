package io.nirahtech.fragments.artificialintelligence.neuralnetwork;

import java.io.Serializable;
import java.util.Optional;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.ActivationFunction;

/**
 * Représente un neurone dans un réseau neuronal computationnel.
 * Un neurone computationnel est responsable du calcul des entrées, de l'activation, 
 * de la propagation des sorties et de l'apprentissage dans le cadre d'un réseau de neurones.
 * Cette interface définit les méthodes permettant de gérer les caractéristiques d'un neurone, 
 * y compris ses entrées, ses poids synaptiques, sa fonction d'activation, et les paramètres d'apprentissage.
 */
public interface ComputationalNeuron extends Serializable {

    /**
     * Retourne l'identifiant unique du neurone.
     * 
     * @return L'identifiant du neurone.
     */
    long getIdentifier();

    /**
     * Retourne l'indice du neurone dans le réseau.
     * 
     * @return L'indice du neurone.
     */
    int getIndex();

    /**
     * Retourne le type du neurone, par exemple "input", "hidden", "output".
     * 
     * @return Le type du neurone.
     */
    NeuronType getNeuronType();

    /**
     * Indique si la fonction d'activation est activée pour ce neurone.
     * 
     * @return True si la fonction d'activation est activée, false sinon.
     */
    boolean isActivationFunctionEnabled();

    /**
     * Retourne la fonction d'activation du neurone.
     * 
     * @return L'instance de la fonction d'activation associée à ce neurone.
     */
    Optional<ActivationFunction> getActivationFunction();

    /**
     * Retourne les entrées du neurone sous forme de tableau de doubles.
     * 
     * @return Un tableau de doubles représentant les entrées du neurone.
     */
    double[] getInputs();

    /**
     * Retourne les poids synaptiques du neurone sous forme de tableau de doubles.
     * 
     * @return Un tableau de doubles représentant les poids synaptiques du neurone.
     */
    double[] getSynapticWeights();

    /**
     * Retourne le biais du neurone.
     * 
     * @return La valeur du biais du neurone.
     */
    double getBias();

    /**
     * Retourne l'entrée nette du neurone (entrée pondérée avant activation).
     * 
     * @return La somme pondérée des entrées du neurone.
     */
    double getNetInput();

    /**
     * Retourne la sortie du neurone après activation.
     * 
     * @return La sortie du neurone.
     */
    double getOutput();

    /**
     * Retourne l'historique des dernières sorties du neurone.
     * 
     * @return Un tableau de doubles représentant les dernières sorties du neurone.
     */
    double[] getLastOutputs();

    /**
     * Retourne l'historique des dernières entrées du neurone.
     * 
     * @return Un tableau de doubles représentant les dernières entrées du neurone.
     */
    double[] getLastInputs();

    /**
     * Retourne le taux d'apprentissage du neurone.
     * 
     * @return Le taux d'apprentissage du neurone.
     */
    double getLearningRate();

    /**
     * Retourne la valeur du delta (erreur) associée au neurone.
     * 
     * @return Le delta du neurone.
     */
    double getDelta();

    /**
     * Retourne l'historique des deltas précédents du neurone.
     * 
     * @return Un tableau de doubles représentant l'historique des deltas.
     */
    double[] getPreviousDeltas();

    /**
     * Retourne le facteur de régularisation du neurone.
     * 
     * @return Le facteur de régularisation du neurone.
     */
    double getRegularizationFactor();

    /**
     * Retourne la valeur du momentum pour l'optimisation du neurone.
     * 
     * @return Le momentum du neurone.
     */
    double getMomentum();

    /**
     * Retourne l'historique des mises à jour des poids du neurone.
     * 
     * @return Un tableau de doubles représentant l'historique des mises à jour de poids.
     */
    double[] getWeightUpdatesHistory();

    /**
     * Retourne l'historique des gradients accumulés du neurone.
     * 
     * @return Un tableau de doubles représentant les gradients accumulés.
     */
    double[] getAccumulatedGradient();

    /**
     * Retourne la première estimation des moments du neurone.
     * 
     * @return Un tableau de doubles représentant les moments.
     */
    double[] getSecondMomentEstimate();

    /**
     * Retourne l'état d'activation du neurone (utilisé dans des architectures récurrentes comme les RNN, LSTM, GRU).
     * 
     * @return L'état d'activation du neurone.
     */
    double getActivationState();

    /**
     * Retourne la mémoire à court terme du neurone (utilisé dans des architectures récurrentes comme les LSTM).
     * 
     * @return La mémoire à court terme du neurone.
     */
    double getShortTermMemory();

    /**
     * Retourne la valeur de la porte d'oubli (utilisé dans des architectures comme LSTM).
     * 
     * @return La valeur de la porte d'oubli.
     */
    double getForgetGate();

    /**
     * Retourne la valeur de la porte d'entrée (utilisé dans des architectures comme LSTM).
     * 
     * @return La valeur de la porte d'entrée.
     */
    double getInputGate();

    /**
     * Retourne la valeur de la porte de sortie (utilisé dans des architectures comme LSTM).
     * 
     * @return La valeur de la porte de sortie.
     */
    double getOutputGate();

    /**
     * Indique si le neurone utilise la fonction Softmax.
     * 
     * @return True si le neurone utilise la fonction Softmax, false sinon.
     */
    boolean isSoftmax();

    /**
     * Retourne la sortie brute du neurone après application de la fonction Softmax.
     * 
     * @return La sortie brute après Softmax.
     */
    double getRawSoftmaxOutput();

    /**
     * Retourne les connexions de saut du neurone (si elles existent).
     * 
     * @return Un tableau d'entiers représentant les connexions de saut.
     */
    int[] getSkipConnections();

    /**
     * Retourne le facteur d'attention du neurone (utilisé dans les architectures d'attention).
     * 
     * @return Le facteur d'attention.
     */
    double getAttentionFactor();

    /**
     * Retourne l'historique des activations du neurone.
     * 
     * @return Un tableau de doubles représentant l'historique des activations.
     */
    double[] getActivationHistory();

    /**
     * Retourne le seuil d'activation du neurone.
     * 
     * @return Le seuil d'activation.
     */
    double getActivationThreshold();

    /**
     * Retourne le taux de dropout du neurone.
     * 
     * @return Le taux de dropout.
     */
    double getDropoutRate();

    /**
     * Calcule l'entrée nette du neurone (somme pondérée des entrées).
     * Cette méthode doit être appelée avant l'activation.
     */
    void computeNetInput();

    /**
     * Applique la fonction d'activation au neurone pour calculer sa sortie.
     */
    void activate();

    /**
     * Met à jour les poids du neurone en fonction de l'apprentissage.
     */
    void updateWeights();

    /**
     * Réinitialise l'état du neurone.
     */
    void reset();
}
