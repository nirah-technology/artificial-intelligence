package io.nirahtech.fragments.artificialintelligence.neuralnetwork.mlp;

import java.util.Objects;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.AbstractNeuralNetwork;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.NeuralLayer;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.optimizers.Optimizer;

/**
 * Réseau de neurones à propagation avant (FeedForward) à plusieurs couches (Perceptron multicouche).
 * Cette classe implémente un réseau de neurones feedforward pour des tâches de classification
 * et de régression (prédiction de valeurs).
 * 
 * Elle utilise la rétropropagation pour l'apprentissage en ajustant les poids des connexions
 * entre les neurones en fonction des erreurs commises.
 */
public final class FeedForwardMultiLayerPerceptronNeuralNetwork extends AbstractNeuralNetwork {
    private static final long serialVersionUID = 1L;

    /**
     * FOnction d'optimisation.
     */
    private final Optimizer optimizer;


    /**
     * Constructeur pour créer un réseau de neurones à propagation avant avec plusieurs couches cachées.
     * 
     * @param inputLayer la couche d'entrée du réseau de neurones.
     * @param hiddenLayers les couches cachées du réseau de neurones.
     * @param outputLayer la couche de sortie du réseau de neurones.
     * @param learningRate le taux d'apprentissage pour l'optimisation des poids.
     * @param optimizer la fonciton d'optimisation.
     */
    public FeedForwardMultiLayerPerceptronNeuralNetwork(final NeuralLayer inputLayer, final NeuralLayer[] hiddenLayers, final NeuralLayer outputLayer, final double learningRate, final Optimizer optimizer) {
        super(inputLayer, hiddenLayers, outputLayer, learningRate);
        this.optimizer = optimizer;
        if (Objects.nonNull(this.optimizer)) {
            this.optimizer.initialize(this.countWeights());
        }
    }

    /**
     * Applique la rétropropagation de l'erreur à travers les couches du réseau.
     * Cette méthode met à jour les poids des neurones en fonction des erreurs
     * calculées à la sortie du réseau et rétropropagées à travers les couches cachées et d'entrée.
     * 
     * @param outputErrors les erreurs calculées à la sortie du réseau.
     * @return les erreurs calculées pour la couche d'entrée (ou pour la couche de sortie si aucune couche cachée).
     */
    @Override
    public double[] backPropagate(double[] outputErrors) {
        // Calculer les deltas pour la couche de sortie
        this.outputLayer.calculerDeltas(outputErrors);
        
        // Rétropropager l'erreur pour les couches cachées
        double[] nextLayerErrors = outputErrors;
        for (int i = this.hiddenLayers.length - 1; i >= 0; i--) {
            NeuralLayer currentLayer = this.hiddenLayers[i];
            NeuralLayer nextLayer = (i == this.hiddenLayers.length - 1) ? this.outputLayer : this.hiddenLayers[i + 1];
            
            double[] layerErrors = new double[currentLayer.getOutputSize()];
            
            // Calculer les erreurs pour chaque neurone de la couche courante
            for (int j = 0; j < currentLayer.getOutputSize(); j++) {
                double error = 0.0;
                
                // Sommer les erreurs pondérées provenant de la couche suivante
                for (int k = 0; k < nextLayer.getOutputSize(); k++) {
                    error += nextLayer.getNeurone(k).getDelta() * nextLayer.getNeurone(k).getWeight(j + 1);
                }
                
                layerErrors[j] = error;
            }
            
            // Calculer les deltas pour cette couche
            currentLayer.calculerDeltas(layerErrors);
            nextLayerErrors = layerErrors; // Garder l'erreur pour la couche suivante
        }
        
        // Calculer les erreurs pour la couche d'entrée
        double[] inputLayerErrors = new double[this.inputLayer.getOutputSize()];
        if (this.hiddenLayers.length > 0) {
            NeuralLayer nextLayer = this.hiddenLayers[0];
            
            for (int j = 0; j < this.inputLayer.getOutputSize(); j++) {
                double error = 0.0;
                
                for (int k = 0; k < nextLayer.getOutputSize(); k++) {
                    error += nextLayer.getNeurone(k).getDelta() * nextLayer.getNeurone(k).getWeight(j + 1);
                }
                
                inputLayerErrors[j] = error;
            }
            
            // Appliquer les deltas pour la couche d'entrée
            this.inputLayer.calculerDeltas(inputLayerErrors);
        }
        
        // Ajuster les poids de toutes les couches
        this.adjustWeights();
        
        // Retourner les erreurs en fonction de la présence de couches cachées
        if (this.hiddenLayers.length > 0) {
            return inputLayerErrors;
        } else {
            return outputErrors;
        }
    }


    @Override
    public void train(double[][] inputs, double[][] expectedOutputs, int epochs) {
        train(inputs, expectedOutputs, epochs, 0.001);
    }

    @Override
    public void train(double[][] inputs, double[][] expectedOutputs, int epochs, double erreurCible) {
        if (inputs.length != expectedOutputs.length) {
            throw new IllegalArgumentException("Le nombre d'entrées doit correspondre au nombre de sorties attendues");
        }

        for (int epoch = 0; epoch < epochs; epoch++) {
            double erreurTotale = 0.0;

            // Mélanger les données pour éviter un biais
            shuffleData(inputs, expectedOutputs);
            for (int i = 0; i < inputs.length; i++) {
                double[] outputs = this.evaluate(inputs[i]);
                double[] errors = new double[outputs.length];

                for (int j = 0; j < outputs.length; j++) {
                    errors[j] = expectedOutputs[i][j] - outputs[j];
                    erreurTotale += Math.pow(errors[j], 2);
                }

                this.backPropagate(errors);

                if (this.optimizer != null) {
                    this.optimizer.optimize(this.getWeights(), errors);
                }
            }

            erreurTotale = erreurTotale / (2 * inputs.length);

            // Affichage de l'erreur toutes les 100 époques
            if (epoch % 100 == 0) {
                System.out.println("Époque " + epoch + ": Erreur = " + erreurTotale);
            }

            // Vérification si l'erreur cible est atteinte
            if (erreurTotale <= erreurCible) {
                System.out.println("Erreur cible atteinte à l'époque " + epoch + ": " + erreurTotale);
                this.isTrained = true;
                break;
            }
        }
        this.isTrained = true;
    }

    

    /**
     * Prédit la classe à laquelle appartient un échantillon donné en fonction de ses entrées.
     * 
     * @param inputs les données d'entrée à classer.
     * @return l'indice de la classe prédite (le neurone ayant la sortie la plus élevée).
     */
    public int predict(double[] inputs) {
        Objects.requireNonNull(inputs);
        double[] outputs = this.evaluate(inputs);
        int indexMax = 0;
        
        // Trouver l'indice du neurone avec la plus haute sortie
        for (int i = 1; i < outputs.length; i++) {
            if (outputs[i] > outputs[indexMax]) {
                indexMax = i;
            }
        }
        
        return indexMax;
    }
    
    /**
     * Évalue un échantillon d'entrée et effectue la propagation à travers les couches du réseau.
     * 
     * @param input les données d'entrée à évaluer.
     * @return le vecteur des sorties du réseau après propagation.
     */
    public double[] evaluate(final double[] input) {
        Objects.requireNonNull(input);
        double[] inputForLayer = input;
        double[] outputForLayer;
        this.clear();
        
        // Propagation à travers la couche d'entrée
        outputForLayer = this.inputLayer.evaluate(inputForLayer);
        inputForLayer = outputForLayer;
        
        // Propagation à travers les couches cachées
        for (final NeuralLayer hiddenLayer : this.hiddenLayers) {
            outputForLayer = hiddenLayer.evaluate(inputForLayer);
            inputForLayer = outputForLayer;
        }
        
        // Propagation à travers la couche de sortie
        outputForLayer = this.outputLayer.evaluate(inputForLayer);
        
        return outputForLayer;
    }

}
