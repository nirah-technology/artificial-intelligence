package io.nirahtech.fragments.artificialintelligence.neuralnetwork;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.exceptions.NeuralNetworkException;

/**
 * Interface représentant un entraîneur pour un réseau de neurones.
 * L'entraîneur est responsable de l'ajustement des poids du réseau de neurones 
 * à travers plusieurs itérations (epochs) afin de minimiser l'erreur entre les sorties 
 * prévues et les sorties attendues.
 * 
 * Il peut exister des versions de l'entraîneur qui s'arrêtent avant la fin des epochs 
 * si un seuil d'erreur cible est atteint.
 * 
 * L'interface définit des méthodes pour entraîner le réseau et vérifier s'il est entraîné.
 */
public interface Trainer {
    /**
     * Entraîne le réseau de neurones en utilisant les données fournies.
     * Cette méthode ajuste les poids du réseau à travers plusieurs itérations (epochs) 
     * afin de minimiser l'erreur entre les sorties prévues et les sorties attendues.
     * 
     * @param inputs         Matrice des entrées du réseau de neurones. Chaque ligne représente un ensemble d'entrées.
     * @param expectedOutputs Matrice des sorties attendues correspondant aux entrées. Chaque ligne représente une sortie cible.
     * @param epochs         Nombre d'itérations d'entraînement à effectuer.
     */
    void train(double[][] inputs, double[][] expectedOutputs, int epochs);

    /**
     * Entraîne le réseau de neurones en utilisant les données fournies.
     * Cette méthode ajuste les poids du réseau à travers plusieurs itérations (epochs) 
     * afin de minimiser l'erreur entre les sorties prévues et les sorties attendues.
     * 
     * @param inputs         Matrice des entrées du réseau de neurones. Chaque ligne représente un ensemble d'entrées.
     * @param expectedOutputs Matrice des sorties attendues correspondant aux entrées. Chaque ligne représente une sortie cible.
     * @param epochs         Nombre d'itérations d'entraînement à effectuer.
     * @param erreurCible    Seuil d'erreur minimal à atteindre pour arrêter l'entraînement avant la fin des epochs.
     */
    void train(double[][] inputs, double[][] expectedOutputs, int epochs, double erreurCible);

    /**
     * Indique si le modèle est entrainé.
     * @return Vrai ou faux.
     */
    boolean isTrained();
}
