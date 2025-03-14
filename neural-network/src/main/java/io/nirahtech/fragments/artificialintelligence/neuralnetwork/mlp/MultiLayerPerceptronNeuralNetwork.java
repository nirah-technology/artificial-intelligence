package io.nirahtech.fragments.artificialintelligence.neuralnetwork.mlp;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.NeuralNetwork;

/**
 * Interface représentant un réseau de neurones à perceptron multicouche (MLP).
 * 
 * Cette interface étend l'interface {@link NeuralNetwork} et représente un réseau de neurones spécifique
 * qui utilise plusieurs couches cachées pour résoudre des problèmes d'apprentissage supervisé.
 * 
 * Un perceptron multicouche est un modèle d'IA composé de plusieurs couches de neurones : une couche d'entrée,
 * une ou plusieurs couches cachées, et une couche de sortie. Ce type de réseau est capable de modéliser des
 * relations complexes dans les données en apprenant des représentations de plus en plus abstraites à chaque couche.
 * 
 * Les perceptrons multicouches sont largement utilisés dans des domaines comme la classification, la régression,
 * et l'apprentissage des représentations.
 * 
 * Cette interface peut être implémentée pour fournir des méthodes spécifiques et des comportements particuliers
 * liés à l'entraînement, l'évaluation et la gestion des réseaux de neurones à perceptron multicouche.
 * 
 * Exemple d'utilisation :
 * <pre>
 * MultiLayerPerceptronNeuralNetwork mlp = new YourMLPImplementation();
 * mlp.train(trainingData);
 * double[] predictions = mlp.predict(inputData);
 * </pre>
 * 
 * @see NeuralNetwork
 * @author Nicolas METIVIER
 * @version 1.0
 */
public interface MultiLayerPerceptronNeuralNetwork extends NeuralNetwork {
    // L'interface ne définit aucune méthode supplémentaire pour le moment, elle se contente d'étendre l'interface NeuralNetwork.
}
