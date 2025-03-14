package io.nirahtech.fragments.artificialintelligence.neuralnetwork;

import java.io.Serializable;
import java.util.Collection;

/**
 * Représente un réseau de neurones dans le cadre d'un modèle d'apprentissage supervisé.
 * Un réseau de neurones est une architecture permettant de traiter des données via des couches de neurones interconnectées.
 * Cette interface définit les méthodes de base nécessaires pour entraîner et utiliser un réseau de neurones.
 * <p>
 * Elle inclut des méthodes pour effectuer des prédictions, calculer les sorties, appliquer la rétropropagation,
 * gérer le taux d'apprentissage et effectuer une réinitialisation de l'état du réseau.
 * </p>
 * <p>
 * <strong>Applications :</strong> L'interface est utilisée pour définir les comportements fondamentaux des réseaux de neurones,
 * incluant l'entraînement, l'évaluation, et la gestion des hyperparamètres comme le taux d'apprentissage.
 * </p>
 * <p>
 * Cette interface étend l'interface {@link Trainer} pour définir des capacités d'entraînement du réseau de neurones.
 * Elle est également sérialisable pour permettre la sauvegarde et le chargement du modèle entraîné.
 * </p>
 * 
 * @see Trainer
 */
public interface NeuralNetwork extends Trainer, Serializable {

    /**
     * Effectue une prédiction sur un ensemble d'entrées données par le réseau de neurones.
     * Cette méthode calcule les sorties du réseau à partir des entrées fournies, généralement après un processus d'évaluation
     * sur les couches du réseau.
     * <p>
     * La prédiction consiste à propager les entrées à travers les couches du réseau pour produire une sortie, qui est
     * ensuite renvoyée sous forme de tableau de valeurs.
     * </p>
     *
     * @param inputs Un tableau de valeurs d'entrée représentant les données à prédire.
     * @return Un entier représentant la classe ou la catégorie prédite par le réseau de neurones.
     *         Par exemple, dans une classification, cela pourrait être l'indice de la classe la plus probable.
     * @throws IllegalArgumentException Si les dimensions des entrées ne correspondent pas à celles attendues par le réseau.
     */
    int predict(double[] inputs);

    /**
     * Évalue le réseau de neurones en fonction des entrées fournies.
     * Cette méthode effectue un passage avant dans le réseau (forward pass) pour calculer les sorties
     * à partir des entrées données. Cela inclut la propagation des entrées à travers les couches et l'application des fonctions
     * d'activation pour obtenir les résultats.
     * 
     * @param input Un tableau de valeurs représentant les entrées du réseau.
     * @return Un tableau de valeurs représentant les sorties du réseau.
     *         Cela pourrait être un vecteur de probabilités dans une classification ou des valeurs continues dans une régression.
     * @throws IllegalArgumentException Si les dimensions des entrées ne correspondent pas à celles attendues par le réseau.
     */
    double[] evaluate(final double[] input);

    /**
     * Retourne le nombre total de couches dans le réseau de neurones.
     * Cette méthode est utile pour obtenir la taille ou la structure du réseau, notamment
     * pour les processus d'entraînement ou d'évaluation.
     * 
     * @return Le nombre de couches dans le réseau.
     */
    int countLayers();

    /**
     * Effectue la rétropropagation des gradients à travers le réseau de neurones.
     * Cette méthode est utilisée pendant l'entraînement pour ajuster les poids du réseau en fonction des erreurs
     * calculées à l'issue de la propagation avant. Les gradients des erreurs sont utilisés pour calculer
     * les mises à jour des poids à l'aide de l'algorithme de rétropropagation.
     *
     * @param gradients Un tableau de valeurs représentant les gradients calculés pour chaque neurone du réseau
     *                  pendant l'étape de rétropropagation.
     * @return Un tableau de gradients utilisés pour ajuster les poids du réseau.
     *         Ce tableau est retourné après la rétropropagation pour être utilisé dans le processus de mise à jour des poids.
     */
    double[] backPropagate(double[] gradients);

    /**
     * Définit le taux d'apprentissage pour l'entraînement du réseau de neurones.
     * Le taux d'apprentissage est un hyperparamètre qui contrôle la vitesse à laquelle
     * les poids du réseau sont ajustés lors de la rétropropagation.
     * 
     * @param learningRate Le taux d'apprentissage souhaité pour l'entraînement du réseau.
     * @throws IllegalArgumentException Si le taux d'apprentissage est négatif ou nul.
     */
    void setLearningRate(double learningRate);

    /**
     * Obtient le taux d'apprentissage actuel du réseau de neurones.
     * Cette méthode permet de récupérer la valeur du taux d'apprentissage utilisé pour l'entraînement.
     * 
     * @return Le taux d'apprentissage actuellement utilisé par le réseau de neurones.
     */
    double getLearningRate();

    /**
     * Réinitialise l'état du réseau de neurones. Cela permet de nettoyer les informations internes
     * du réseau, comme les activations, les erreurs ou les poids, afin de pouvoir recommencer un nouvel
     * entraînement ou une nouvelle itération.
     * 
     * @see NeuralLayer#clear()
     */
    void clear();

    /**
     * Retourne le nombre total de neurones dans le réseau de neurones.
     * Cette méthode est utile pour obtenir une vue d'ensemble du réseau, notamment pour
     * des tâches de configuration ou de débogage.
     * @return Le nombre total de neurones dans le réseau.
     */
    int countNeurones();

    /**
     * Retourne le nombre total de poids dans le réseau de neurones.
     * Cette méthode est utile pour obtenir une vue d'ensemble du réseau, notamment pour
     * des tâches de configuration ou de débogage.
     * @return Le nombre total de poids dans le réseau.
     */
    int countWeights();
    /**
     * Compte le nombre total de paramètres dans le réseau de neurones (poids + biais).
     * 
     * @return Le nombre total de paramètres.
     */
    long countParameters();

    /**
     * Récupère la couche d'entrée du réseau de neurones.
     * 
     * @return La couche d'entrée.
     */
    NeuralLayer getInputLayer();

    /**
     * Récupère toutes les couches cachées du réseau de neurones.
     * 
     * @return Une collection des couches cachées.
     */
    Collection<NeuralLayer> getHiddenLayers();

    /**
     * Récupère la couche de sortie du réseau de neurones.
     * 
     * @return La couche de sortie.
     */
    NeuralLayer getOutputLayer();

    /**
     * Récupère toutes les couches du réseau de neurones, y compris l'entrée, les couches cachées et la sortie.
     * 
     * @return Une collection de toutes les couches du réseau.
     */
    Collection<NeuralLayer> getAllLayers();

    /**
     * Récupère les poids du réseau de neurones sous forme de tableau unidimensionnel.
     * 
     * @return Les poids du réseau sous forme de tableau unidimensionnel.
     */
    double[] getWeights();
}
