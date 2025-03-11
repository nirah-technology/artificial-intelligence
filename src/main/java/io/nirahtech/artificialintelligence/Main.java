package io.nirahtech.artificialintelligence;

import io.nirahtech.artificialintelligence.neuronalnetwork.NeuronalNetwork;
import io.nirahtech.artificialintelligence.neuronalnetwork.NeuronalNetworkBuilder;
import io.nirahtech.artificialintelligence.neuronalnetwork.mlp.FeedForwardMultiLayerPerceptronNeuronalNetwork;

public class Main {
    public static void main(String[] args) {
        // Exemple: réseau pour le problème XOR (2 entrées, 1 couche cachée de 2 neurones, 1 sortie)
        NeuronalNetworkBuilder builder = FeedForwardMultiLayerPerceptronNeuronalNetwork.builder();
        builder.inputLayerSize(2);
        builder.addHiddenLayer(6);
        builder.outputLayerSize(1);
        builder.learningRate(0.1);
        
        NeuronalNetwork reseau = builder.build();
        
        // Données d'entraînement XOR
        double[][] donnees = {
            {0, 0},
            {0, 1},
            {1, 0},
            {1, 1}
        };
        
        double[][] sortiesAttendues = {
            {1},
            {0},
            {0},
            {1}
        };
        
        // Entraîner le réseau
        reseau.train(donnees, sortiesAttendues, 100_000, 0.001);
        
        // Tester le réseau
        System.out.println("Tests après entraînement:");
        for (int i = 0; i < donnees.length; i++) {
            double[] sorties = reseau.evaluate(donnees[i]);
            System.out.println(donnees[i][0] + " XOR " + donnees[i][1] + " = " + sorties[0]);
        }
    }
}