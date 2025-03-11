package io.nirahtech.artificialintelligence.neuronalnetwork.mlp;

import java.util.Objects;

import io.nirahtech.artificialintelligence.neuronalnetwork.NeuronalLayer;
import io.nirahtech.artificialintelligence.neuronalnetwork.NeuronalNetwork;
import io.nirahtech.artificialintelligence.neuronalnetwork.NeuronalNetworkBuilder;

/**
 * Classification, tâches de régression (prédiction de valeurs)
 */
public final class FeedForwardMultiLayerPerceptronNeuronalNetwork implements NeuronalNetwork {
    private static final long serialVersionUID = 1L;
    
    private final NeuronalLayer inputLayer;
    private final NeuronalLayer[] hiddenLayers;
    private final NeuronalLayer outputLayer;
    private double tauxApprentissage;

    public FeedForwardMultiLayerPerceptronNeuronalNetwork(final NeuronalLayer inputLayer, final NeuronalLayer[] hiddenLayers, final NeuronalLayer outputLayer, final double tauxApprentissage) {
        Objects.requireNonNull(inputLayer);
        Objects.requireNonNull(hiddenLayers);
        Objects.requireNonNull(outputLayer);
        this.inputLayer = inputLayer;
        this.hiddenLayers = hiddenLayers;
        this.outputLayer = outputLayer;
        this.tauxApprentissage = tauxApprentissage;
    }

    public double[] evaluate(final double[] input) {
        Objects.requireNonNull(input);
        double[] inputForLayer = input;
        double[] outputForLayer;
        this.clear();
        
        // Propagation à travers la couche d'entrée
        outputForLayer = this.inputLayer.evaluate(inputForLayer);
        inputForLayer = outputForLayer;
        
        // Propagation à travers les couches cachées
        for (final NeuronalLayer hiddenLayer : this.hiddenLayers) {
            outputForLayer = hiddenLayer.evaluate(inputForLayer);
            inputForLayer = outputForLayer;
        }
        
        // Propagation à travers la couche de sortie
        outputForLayer = this.outputLayer.evaluate(inputForLayer);
        
        return outputForLayer;
    }

    public void clear() {
        this.inputLayer.clear();
        for (NeuronalLayer neuronalLayer : hiddenLayers) {
            neuronalLayer.clear();
        }
        this.outputLayer.clear();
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
            
            // Mélanger les données
            shuffleData(inputs, expectedOutputs);
            
            for (int i = 0; i < inputs.length; i++) {
                double[] outputs = this.evaluate(inputs[i]);
                double[] errors = new double[outputs.length];

                for (int j = 0; j < outputs.length; j++) {
                    errors[j] = expectedOutputs[i][j] - outputs[j];
                    erreurTotale += Math.pow(errors[j], 2);
                }

                this.backPropagate(errors);
            }
            
            erreurTotale = erreurTotale / (2 * inputs.length);
            
            // Afficher l'erreur toutes les 100 époques
            if (epoch % 100 == 0) {
                System.out.println("Époque " + epoch + ": Erreur = " + erreurTotale);
            }
            
            // Vérifier si l'erreur cible est atteinte
            if (erreurTotale <= erreurCible) {
                System.out.println("Erreur cible atteinte à l'époque " + epoch + ": " + erreurTotale);
                break;
            }
        }
    }
    
    private void shuffleData(double[][] donnees, double[][] sortiesAttendues) {
        for (int i = donnees.length - 1; i > 0; i--) {
            int j = (int) (Math.random() * (i + 1));
            
            // Échanger les données
            double[] tempDonnees = donnees[i];
            donnees[i] = donnees[j];
            donnees[j] = tempDonnees;
            
            // Échanger les sorties attendues correspondantes
            double[] tempSorties = sortiesAttendues[i];
            sortiesAttendues[i] = sortiesAttendues[j];
            sortiesAttendues[j] = tempSorties;
        }
    }

    public double[] backPropagate(double[] outputErrors) {
        // Calculer les deltas pour la couche de sortie
        this.outputLayer.calculerDeltas(outputErrors);
        
        // Rétropropager l'erreur pour les couches cachées
        double[] nextLayerErrors = outputErrors;
        for (int i = this.hiddenLayers.length - 1; i >= 0; i--) {
            NeuronalLayer currentLayer = this.hiddenLayers[i];
            NeuronalLayer nextLayer = (i == this.hiddenLayers.length - 1) ? this.outputLayer : this.hiddenLayers[i + 1];
            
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
            nextLayerErrors = layerErrors; // Keep the error for the next layer.
        }
        
        double[] inputLayerErrors = new double[this.inputLayer.getOutputSize()];
        // Calculer les erreurs pour la couche d'entrée
        if (this.hiddenLayers.length > 0) {
            NeuronalLayer nextLayer = this.hiddenLayers[0];
           
            for (int j = 0; j < this.inputLayer.getOutputSize(); j++) {
                double error = 0.0;
                
                for (int k = 0; k < nextLayer.getOutputSize(); k++) {
                    error += nextLayer.getNeurone(k).getDelta() * nextLayer.getNeurone(k).getWeight(j + 1);
                }
                
                inputLayerErrors[j] = error;
            }
            
            this.inputLayer.calculerDeltas(inputLayerErrors);
        }
        
        // Ajuster les poids de toutes les couches
        this.adjustWeights();
        if(this.hiddenLayers.length > 0){
           return inputLayerErrors; 
        }else{
            return outputErrors;
        }
    }

    
    private void adjustWeights() {
        this.inputLayer.adjustWeights(this.tauxApprentissage);
        
        for (NeuronalLayer layer : this.hiddenLayers) {
            layer.adjustWeights(this.tauxApprentissage);
        }
        
        this.outputLayer.adjustWeights(this.tauxApprentissage);
    }
    
    public int predict(double[] inputs) {
        Objects.requireNonNull(inputs);
        double[] outputs = this.evaluate(inputs);
        int indexMax = 0;
        
        for (int i = 1; i < outputs.length; i++) {
            if (outputs[i] > outputs[indexMax]) {
                indexMax = i;
            }
        }
        
        return indexMax;
    }
    
    public static final NeuronalNetworkBuilder builder() {
        return new NeuronalNetworkBuilder();
    }


    @Override
    public int countLayers() {
        int count = 0;
        if (Objects.nonNull(this.inputLayer)) {
            count++;
        }
        if (Objects.nonNull(this.hiddenLayers)) {
            count += this.hiddenLayers.length;
        }
        if (Objects.nonNull(this.outputLayer)) {
            count++;
        }
        return count;
    }
}
