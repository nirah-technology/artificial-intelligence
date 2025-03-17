package io.nirahtech.fragments.artificialintelligence.neuralnetwork;

/**
 * Enumération représentant les différents types de réseaux de neurones.
 * <p>
 * Cette énumération contient une liste des types de réseaux de neurones les plus courants. Chaque type correspond à une 
 * architecture spécifique utilisée en intelligence artificielle (IA) et apprentissage automatique pour résoudre des 
 * problèmes différents.
 * </p>
 * <p>
 * Voici une explication simple des différents types de réseaux de neurones :
 * </p>
 * <ul>
 *     <li><strong>MLP (Multi-Layer Perceptron) :</strong> Un réseau de neurones classique à plusieurs couches. Il est souvent utilisé pour des tâches de classification et de régression. Il est composé d'entrées, de couches cachées et de sorties.</li>
 *     <li><strong>LSTM (Long Short-Term Memory) :</strong> Un type spécial de réseau récurrent qui permet de se souvenir de l'information pendant une longue période. C'est très utile pour les tâches où l'ordre des données est important, comme la traduction automatique ou la reconnaissance vocale.</li>
 *     <li><strong>RBF (Radial Basis Function) :</strong> Un réseau de neurones utilisé principalement pour les tâches de classification. Il utilise une fonction mathématique (la fonction de base radiale) pour transformer les données d'entrée avant de faire une prédiction.</li>
 *     <li><strong>ANN (Artificial Neural Network) :</strong> Terme générique pour désigner n'importe quel réseau de neurones artificiels. C'est l'architecture de base sur laquelle se reposent de nombreux types de réseaux plus complexes.</li>
 *     <li><strong>RNN (Recurrent Neural Network) :</strong> Un réseau de neurones qui est conçu pour traiter des séquences de données, comme du texte ou des séries temporelles. Il utilise des connexions qui permettent de "se souvenir" des informations précédentes dans la séquence.</li>
 *     <li><strong>GRU (Gated Recurrent Units) :</strong> Une version améliorée des RNNs qui utilise des portes pour mieux contrôler les informations qui doivent être "oubliées" ou "gardées". Cela permet de résoudre certains problèmes de mémoire à long terme dans les RNN classiques.</li>
 *     <li><strong>CNN (Convolutional Neural Network) :</strong> Un type de réseau de neurones principalement utilisé pour l'analyse d'images. Il est particulièrement efficace pour la reconnaissance d'objets, les visages, et autres tâches liées à la vision par ordinateur.</li>
 * </ul>
 * 
 * <p>
 * En résumé, chaque type de réseau de neurones a des caractéristiques uniques adaptées à des types de données ou des problèmes spécifiques. Par exemple, les <code>CNN</code> sont excellents pour traiter des images, tandis que les <code>LSTM</code> sont parfaits pour gérer des données temporelles ou séquentielles comme du texte ou des séries chronologiques.
 * </p>
 * 
 * <p>
 * Vous pouvez utiliser cette énumération pour spécifier le type de réseau de neurones que vous souhaitez créer ou utiliser dans votre projet d'intelligence artificielle.
 * </p>
 */
public enum NeuronalNetworkType {
    /**
     * Multi-Layer Perceptron (MLP) : un réseau de neurones à plusieurs couches utilisé pour des tâches de classification
     * et de régression. Il est composé de couches d'entrées, de couches cachées et de couches de sortie.
     * Ce réseau est utilisé dans des applications comme la reconnaissance de formes, l'analyse prédictive et d'autres tâches.
     */
    MLP,  // Multi-Layer Perceptron
    
    /**
     * Long Short-Term Memory (LSTM) : un type de réseau récurrent qui excelle dans le traitement de données séquentielles,
     * telles que le texte ou les séries temporelles. Il est particulièrement utile pour les tâches où l'information doit être
     * retenue pendant longtemps, comme la traduction de texte ou la reconnaissance vocale.
     */
    LSTM, // Long Short-Term Memory
    
    /**
     * Radial Basis Function (RBF) : un réseau de neurones utilisé principalement pour des tâches de classification.
     * Il transforme les données d'entrée en appliquant une fonction mathématique spécifique, puis effectue la classification.
     * Il est souvent utilisé dans des applications comme la reconnaissance de motifs et l'approximation de fonctions.
     */
    RBF,  // Radial Basis Function
    
    /**
     * Artificial Neural Network (ANN) : terme générique pour désigner tout type de réseau de neurones artificiels.
     * Il est la base de tous les autres types de réseaux de neurones et peut être utilisé pour une variété de tâches d'IA.
     * Il comprend des entrées, des couches cachées et des sorties pour effectuer des prédictions ou des classifications.
     */
    ANN,  // Artificial Neural Network
    
    /**
     * Recurrent Neural Network (RNN) : un réseau de neurones spécialement conçu pour les données séquentielles,
     * comme du texte, des séries temporelles ou des séquences audio. Les RNNs peuvent "se souvenir" des informations précédentes
     * dans la séquence et utiliser ces informations pour effectuer des prédictions sur les éléments suivants.
     */
    RNN,  // Recurrent Neural Network
    
    /**
     * Gated Recurrent Units (GRU) : une version améliorée des RNNs, qui utilise des portes pour contrôler quelles informations
     * doivent être conservées ou oubliées. Les GRUs sont plus rapides et moins complexes que les LSTMs tout en offrant des performances
     * similaires pour des tâches comme la traduction automatique et la reconnaissance vocale.
     */
    GRU,  // Gated Recurrent Units
    
    /**
     * Convolutional Neural Network (CNN) : un réseau de neurones particulièrement efficace pour traiter des données sous forme
     * d'images. Il est utilisé pour des tâches comme la reconnaissance d'objets, la détection de visages et la classification d'images.
     * Les CNNs utilisent des "convolutions" pour extraire des caractéristiques locales des images avant de faire des prédictions.
     */
    CNN   // Convolutional Neural Network
}
