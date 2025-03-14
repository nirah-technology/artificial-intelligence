package io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions;

/**
 * Enumération représentant les différentes fonctions d'activation disponibles pour les réseaux de neurones.
 * 
 * Chaque valeur de cette énumération correspond à une fonction d'activation spécifique, utilisée pour introduire des non-linéarités
 * dans les réseaux de neurones. Ces fonctions sont appliquées aux sorties des neurones pour permettre l'apprentissage de modèles
 * complexes.
 * 
 * L'énumération fournit un accès facile aux instances concrètes des fonctions d'activation courantes comme :
 * - Sigmoïde (SIGMOID)
 * - Tangente hyperbolique (TANH)
 * - Fonction linéaire (LINEAR)
 * - ReLU (RELU)
 * - Leaky ReLU (LEAKY_RELU)
 * - Softmax (SOFTMAX)
 * - Fonction seuil (STEP)
 * 
 * Chaque constante de l'énumération contient une instance de la classe correspondante à la fonction d'activation, ce qui permet
 * d'accéder à la logique de transformation définie par cette fonction.
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public enum ActivationFunctions {

    /**
     * Fonction d'activation Sigmoïde.
     * La sigmoïde est une fonction d'activation classique qui transforme les valeurs en un intervalle de [0, 1].
     * 
     * @see Sigmoid
     */
    SIGMOID(new Sigmoid()),

    /**
     * Fonction d'activation Tangente Hyperbolique (Tanh).
     * La tangente hyperbolique transforme les valeurs en un intervalle de [-1, 1].
     * 
     * @see Tanh
     */
    TANH(new Tanh()),

    /**
     * Fonction d'activation Linéaire.
     * La fonction linéaire retourne la valeur d'entrée sans modification.
     * Elle est souvent utilisée dans la couche de sortie des réseaux de neurones de régression.
     * 
     * @see Linear
     */
    LINEAR(new Linear()),

    /**
     * Fonction d'activation ReLU (Rectified Linear Unit).
     * ReLU transforme toutes les valeurs négatives en zéro, tandis que les valeurs positives restent inchangées.
     * 
     * @see ReLU
     */
    RELU(new ReLU()),

    /**
     * Fonction d'activation Leaky ReLU (ReLU avec pente faible).
     * Leaky ReLU est une variante de ReLU qui permet un petit gradient pour les valeurs négatives, 
     * ce qui aide à éviter les problèmes de "morts de neurones" dans les réseaux de neurones profonds.
     * 
     * @see LeakyReLU
     */
    LEAKY_RELU(new LeakyReLU()),

    /**
     * Fonction d'activation Softmax.
     * Softmax transforme un vecteur de valeurs en une distribution de probabilité, avec des valeurs comprises entre 0 et 1,
     * dont la somme est égale à 1.
     * 
     * @see Softmax
     */
    SOFTMAX(new Softmax()),

    /**
     * Fonction d'activation Seuil (Step).
     * La fonction Step renvoie 1 pour les valeurs supérieures à un seuil et 0 pour les valeurs inférieures ou égales au seuil.
     * 
     * @see Step
     */
    STEP(new Step());

    private final ActivationFunction function;

    /**
     * Constructeur de l'énumération.
     * 
     * Ce constructeur permet d'initialiser chaque constante de l'énumération avec l'instance correspondante
     * de la fonction d'activation.
     * 
     * @param function L'instance de la fonction d'activation à associer à la constante.
     */
    private ActivationFunctions(final ActivationFunction function) {
        this.function = function;
    }

    /**
     * Retourne l'instance de la fonction d'activation associée à la constante de l'énumération.
     * 
     * Cette méthode permet d'obtenir l'instance concrète de la fonction d'activation, qui peut ensuite
     * être utilisée pour effectuer l'application de la fonction ou calculer ses dérivées.
     * 
     * @return L'instance de la fonction d'activation.
     */
    public ActivationFunction getFunction() {
        return this.function;
    }
}
