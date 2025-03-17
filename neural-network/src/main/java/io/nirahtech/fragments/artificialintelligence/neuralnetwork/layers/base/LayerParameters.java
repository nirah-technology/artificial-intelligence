package io.nirahtech.fragments.artificialintelligence.neuralnetwork.layers.base;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.ActivationFunction;

public class LayerParameters {

    private int numberOfNeurons;  // Nombre de neurones dans la couche (pour les couches FullyConnected, par exemple)
    private int kernelSize;  // Taille du noyau pour les couches de convolution
    private int numberOfFilters;  // Nombre de filtres pour les couches de convolution
    private double learningRate;  // Taux d'apprentissage de la couche
    private double dropoutRate;  // Taux de dropout (utilisé pour éviter le surapprentissage)
    private ActivationFunction activationFunction;  // Fonction d'activation à utiliser pour cette couche (par exemple, "ReLU", "Sigmoid")

    /**
     * Constructeur par défaut pour les paramètres de la couche.
     */
    public LayerParameters() {
        this.numberOfNeurons = 0;
        this.kernelSize = 0;
        this.numberOfFilters = 0;
        this.learningRate = 0.01;  // Valeur par défaut pour le taux d'apprentissage
        this.dropoutRate = 0.5;  // Valeur par défaut pour le taux de dropout
        this.activationFunction = null;  // Valeur par défaut pour la fonction d'activation
    }

    /**
     * Constructeur avec des paramètres personnalisés pour la couche.
     *
     * @param numberOfNeurons Nombre de neurones dans la couche.
     * @param kernelSize Taille du noyau pour les couches de convolution.
     * @param numberOfFilters Nombre de filtres pour les couches de convolution.
     * @param learningRate Taux d'apprentissage de la couche.
     * @param dropoutRate Taux de dropout.
     * @param activationFunction Fonction d'activation de la couche.
     */
    public LayerParameters(int numberOfNeurons, int kernelSize, int numberOfFilters, double learningRate, double dropoutRate, ActivationFunction activationFunction) {
        this.numberOfNeurons = numberOfNeurons;
        this.kernelSize = kernelSize;
        this.numberOfFilters = numberOfFilters;
        this.learningRate = learningRate;
        this.dropoutRate = dropoutRate;
        this.activationFunction = activationFunction;
    }

    // Getters et Setters pour tous les paramètres
    public int getNumberOfNeurons() {
        return numberOfNeurons;
    }

    public void setNumberOfNeurons(int numberOfNeurons) {
        this.numberOfNeurons = numberOfNeurons;
    }

    public int getKernelSize() {
        return kernelSize;
    }

    public void setKernelSize(int kernelSize) {
        this.kernelSize = kernelSize;
    }

    public int getNumberOfFilters() {
        return numberOfFilters;
    }

    public void setNumberOfFilters(int numberOfFilters) {
        this.numberOfFilters = numberOfFilters;
    }

    public double getLearningRate() {
        return learningRate;
    }

    public void setLearningRate(double learningRate) {
        this.learningRate = learningRate;
    }

    public double getDropoutRate() {
        return dropoutRate;
    }

    public void setDropoutRate(double dropoutRate) {
        this.dropoutRate = dropoutRate;
    }

    public ActivationFunction getActivationFunction() {
        return activationFunction;
    }

    public void setActivationFunction(ActivationFunction activationFunction) {
        this.activationFunction = activationFunction;
    }

    public int countParameters() {
        int totalParameters = 0;

        // Calcul pour une couche Fully Connected
        if (numberOfNeurons > 0) {
            totalParameters += numberOfNeurons;  // Chaque neurone a un biais
            // Supposons que chaque neurone est connecté à tous les neurones de la couche précédente
            totalParameters += numberOfNeurons * numberOfNeurons; // Poids entre les neurones
        }

        // Calcul pour une couche Convolutionnelle
        if (numberOfFilters > 0 && kernelSize > 0) {
            totalParameters += kernelSize * kernelSize * numberOfFilters; // Poids du noyau
            totalParameters += numberOfFilters; // Biais pour chaque filtre
        }

        // Ajoutez d'autres types de calculs de paramètres selon les couches spéciales
        // Par exemple, pour une couche avec des mécanismes de normalisation ou d'attention

        return totalParameters;
    }


    @Override
    public String toString() {
        return "LayerParameters{" +
                "numberOfNeurons=" + numberOfNeurons +
                ", kernelSize=" + kernelSize +
                ", numberOfFilters=" + numberOfFilters +
                ", learningRate=" + learningRate +
                ", dropoutRate=" + dropoutRate +
                ", activationFunction='" + activationFunction + '\'' +
                '}';
    }
}
