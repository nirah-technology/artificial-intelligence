package io.nirahtech.fragments.artificialintelligence.neuralnetwork;

import java.io.Serializable;
import java.util.Optional;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.ActivationFunction;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.Softmax;

/**
 * Représente une couche de neurones dans un réseau de neurones.
 * Cette classe permet de définir une couche composée d'un certain nombre de
 * neurones,
 * d'effectuer des calculs sur les entrées et de gérer les poids et les deltas
 * des neurones
 * lors de la phase d'entraînement d'un réseau de neurones.
 * 
 * <p>
 * <strong>Application :</strong> Cette classe est utilisée pour définir des
 * couches dans un réseau de neurones.
 * Elle permet de calculer les sorties en fonction des entrées et d'ajuster les
 * poids des neurones
 * à chaque itération de l'algorithme d'apprentissage (backpropagation).
 * </p>
 * 
 * <p>
 * <strong>Particularité :</strong> La classe utilise des fonctions
 * d'activation, permettant d'ajouter
 * une non-linéarité au réseau, ce qui est essentiel pour que le modèle puisse
 * apprendre des relations complexes.
 * </p>
 */
public class NeuralLayer implements Serializable {
    /**
     * Tableau contenant les neurones de la couche.
     * Chaque élément du tableau représente un neurone qui calcule une sortie en
     * fonction des entrées.
     */
    private final Neurone[] neurones;

    /**
     * Le nombre d'entrées par neurone dans la couche.
     * Chaque neurone reçoit ce nombre d'entrées, correspondant à la taille de la
     * sortie de la couche précédente.
     */
    private final int inputSizePerNeurone;

    /**
     * Le nombre total de neurones dans cette couche.
     * Ce nombre détermine la taille de la sortie de la couche.
     */
    private final int totalNeuronesInLayer;

    /**
     * La fonction d'activation utilisée pour tous les neurones de cette couche.
     * La fonction d'activation applique une transformation non-linéaire aux entrées
     * des neurones,
     * permettant ainsi au réseau de neurones d'apprendre des relations complexes.
     */
    private final ActivationFunction activationFunction;

    /**
     * Tableau contenant les sorties de chaque neurone de la couche.
     * Chaque élément du tableau représente la sortie d'un neurone après application
     * de sa fonction d'activation.
     */
    private double[] outputs;

    private double[] lastOutputs; // Stocke les sorties de tous les neurones de la couche

    /**
     * Crée une nouvelle couche de neurones avec un nombre donné de neurones et une
     * fonction d'activation spécifiée.
     *
     * @param inputSizePerNeurone  Le nombre d'entrées par neurone.
     * @param totalNeuronesInLayer Le nombre total de neurones dans cette couche.
     * @param function             La fonction d'activation utilisée pour tous les
     *                             neurones de la couche.
     * @throws NullPointerException Si la fonction d'activation est {@code null}.
     */
    public NeuralLayer(final int inputSize, final int totalNeuronesInLayer,
            final ActivationFunction function) {
        this.inputSizePerNeurone = inputSize;
        this.lastOutputs = new double[totalNeuronesInLayer];
        this.totalNeuronesInLayer = totalNeuronesInLayer;
        this.activationFunction = function;
        this.neurones = new Neurone[totalNeuronesInLayer];
        this.outputs = new double[totalNeuronesInLayer];

        for (int i = 0; i < neurones.length; i++) {
            final Neurone neurone = Neurone.of(inputSize, function);
            neurones[i] = neurone;
        }

        for (int i = 0; i < this.neurones.length; i++) {
            this.neurones[i].setIndex(i);
        }

    }

    /**
     * Obtient le tableau des neurones de la couche.
     *
     * @return Un tableau des neurones dans la couche.
     */
    public Neurone[] getNeurones() {
        return neurones;
    }

    /**
     * Obtient un neurone spécifique de la couche en fonction de son index.
     *
     * @param index L'index du neurone dans la couche.
     * @return Le neurone à l'index spécifié.
     */
    public Neurone getNeurone(final int index) {
        return this.neurones[index];
    }

    /**
     * Obtient la taille des entrées par neurone.
     *
     * @return Le nombre d'entrées par neurone dans cette couche.
     */
    public int getInputSize() {
        return inputSizePerNeurone;
    }

    /**
     * Obtient la taille des sorties de la couche (c'est-à-dire le nombre de
     * neurones dans la couche).
     *
     * @return Le nombre de neurones dans la couche, équivalant au nombre de
     *         sorties.
     */
    public int getOutputSize() {
        return totalNeuronesInLayer;
    }

    /**
     * Obtient la fonction d'activation utilisée dans la couche.
     *
     * @return La fonction d'activation de cette couche.
     */
    public Optional<ActivationFunction> getActivationFunction() {
        return Optional.ofNullable(this.activationFunction);
    }

    /**
     * Évalue la couche en fonction des entrées données.
     * Chaque neurone de la couche calcule sa sortie en activant ses entrées.
     *
     * @param inputs Un tableau de valeurs d'entrée pour la couche.
     * @return Un tableau des sorties des neurones de la couche.
     */
    public double[] evaluate(final double[] inputs) {
        for (int i = 0; i < this.neurones.length; i++) {
            outputs[i] = this.neurones[i].activate(inputs);
        }
        // On récupère les sorties de chaque neurone
        for (int i = 0; i < this.neurones.length; i++) {
            this.lastOutputs[i] = this.neurones[i].getOutput();
        }

        // Si la fonction d'activation est Softmax, on l'applique à toutes les sorties
        if (this.activationFunction instanceof Softmax) {
            Softmax softmax = (Softmax) this.activationFunction;
            this.lastOutputs = softmax.applyToArray(this.lastOutputs);
            for (int i = 0; i < this.neurones.length; i++) {
                this.neurones[i].output= (this.lastOutputs[i]);
            }
        }

        return this.lastOutputs;
    }
    
    

    /**
     * Calcule les deltas pour chaque neurone de la couche en fonction des erreurs
     * données.
     * Les deltas sont utilisés dans la rétropropagation pour ajuster les poids des
     * neurones.
     *
     * @param erreurs Un tableau des erreurs de sortie, utilisées pour calculer les
     *                deltas.
     */
    public void calculerDeltas(double[] erreurs) {
        if (this.activationFunction instanceof Softmax) {
            Softmax softmax = (Softmax) this.activationFunction;
            double[][] jacobian = softmax.jacobian(this.lastOutputs);
            for (int i = 0; i < this.neurones.length; i++) {
                double deltaTmp = 0.0;
                for (int j = 0; j < jacobian.length; j++) {
                    deltaTmp += erreurs[j] * jacobian[j][i];
                }
                this.neurones[i].setDelta(deltaTmp);
            }
        } else {
            for (int i = 0; i < this.neurones.length; i++) {
                this.neurones[i].calculerDelta(erreurs[i]);
            }
        }

    }

    /**
     * Ajuste les poids des neurones en fonction du taux d'apprentissage.
     * Cette méthode est appelée dans le cadre de l'entraînement du réseau de
     * neurones.
     *
     * @param tauxApprentissage Le taux d'apprentissage utilisé pour ajuster les
     *                          poids.
     */
    public void adjustWeights(double tauxApprentissage) {
        for (Neurone neurone : neurones) {
            neurone.adjustWeights(tauxApprentissage);
        }
    }

    /**
     * Obtient les sorties des neurones de la couche.
     *
     * @return Un tableau des sorties des neurones de la couche.
     */
    public double[] getOutputs() {
        return this.outputs;
    }

    /**
     * Réinitialise tous les neurones de la couche.
     * Cette méthode est utilisée pour nettoyer les informations lors de
     * l'entraînement ou d'une nouvelle itération.
     */
    public void clear() {
        for (Neurone neurone : neurones) {
            neurone.clear();
        }
    }

    /**
     * Compte le nombre de neurones dans la couche.
     * 
     * @return Le nombre de neurones dans la couche.
     */
    public int countNeurones() {
        return this.neurones.length;
    }

    /**
     * Compte le nombre de poids dans la couche.
     * @return Le nombre de poids dans la couche.
     */
    public int countWeights() {
        int totalWeights = 0;
        for (Neurone neurone : this.neurones) {
            totalWeights += neurone.getWeights().length;
        }
        return totalWeights;
    }

    /**
     * Récupère tout les poids de la couche.
     * @return Tableau qui contient les poids de la couche.
     */
    public double[] getWeights() {
        double[] weights = new double[this.countWeights()];
        int index = 0;
        for (Neurone neurone : this.neurones) {
            for (double weight : neurone.getWeights()) {
                weights[index++] = weight;
            }
        }
        return weights;
    }

    /**
     * Compte le nombre de paramètres dans la couche.
     * @return Le nombre de paramètres dans la couche.
     */
    public long countParameters() {
        /// Poids par neurone = inputSizePerNeurone
        // Biais par neurone = 1
        long poids = (long) inputSizePerNeurone * totalNeuronesInLayer;
        long biais = totalNeuronesInLayer;
        
        // Le nombre total de paramètres est la somme des poids et des biais
        return poids + biais;
    }

    /**
     * Crée et retourne une nouvelle instance de {@link NeuralLayer}.
     *
     * @param inputSizePerNeurone Le nombre d'entrées par neurone.
     * @param totalNeurones       Le nombre total de neurones dans cette couche.
     * @param function            La fonction d'activation utilisée dans cette
     *                            couche.
     * @return Une nouvelle instance de {@link NeuralLayer}.
     */
    public static final NeuralLayer of(final int inputSizePerNeurone, final int totalNeurones,
            final ActivationFunction function) {
        return new NeuralLayer(inputSizePerNeurone, totalNeurones, function);
    }
}
