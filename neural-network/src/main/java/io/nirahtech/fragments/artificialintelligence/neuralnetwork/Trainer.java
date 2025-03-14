package io.nirahtech.fragments.artificialintelligence.neuralnetwork;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.exceptions.NeuralNetworkException;

public interface Trainer {
    /**
     * Entraîne le réseau de neurones en utilisant les données fournies.
     * Cette méthode ajuste les poids du réseau à travers plusieurs itérations (epochs) 
     * afin de minimiser l'erreur entre les sorties prévues et les sorties attendues.
     * 
     * @param inputs         Matrice des entrées du réseau de neurones. Chaque ligne représente un ensemble d'entrées.
     * @param expectedOutputs Matrice des sorties attendues correspondant aux entrées. Chaque ligne représente une sortie cible.
     * @param epochs         Nombre d'itérations d'entraînement à effectuer.
     * @throws NeuralNetworkException Si une erreur survient durant l'entraînement, par exemple en cas de données invalides ou d'instabilité numérique.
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
     * @throws NeuralNetworkException Si une erreur survient durant l'entraînement, par exemple en cas de données invalides ou d'instabilité numérique.
     */
    void train(double[][] inputs, double[][] expectedOutputs, int epochs, double erreurCible);


    boolean isTrained();
}
