package io.nirahtech.fragments.artificialintelligence.neuralnetwork;

/**
 * Représente les différents types de neurones dans un réseau neuronal.
 * Cette énumération définit les trois types principaux de neurones utilisés dans les réseaux de neurones :
 * - INPUT : Neurone d'entrée, responsable de recevoir les données d'entrée du réseau.
 * - HIDDEN : Neurone caché, utilisé dans les couches cachées pour traiter les données intermédiaires.
 * - OUTPUT : Neurone de sortie, qui produit la sortie du réseau après traitement des données.
 */
public enum NeuronType {
    
    /**
     * Neurone d'entrée : Ce type de neurone est responsable de recevoir les données d'entrée
     * du réseau neuronal.
     */
    INPUT,

    /**
     * Neurone caché : Ce type de neurone se trouve dans les couches cachées du réseau. 
     * Il reçoit les entrées des neurones précédents et applique une fonction d'activation.
     */
    HIDDEN,

    /**
     * Neurone de sortie : Ce type de neurone est responsable de la sortie finale du réseau neuronal
     * après traitement des données dans les couches précédentes.
     */
    OUTPUT
}
