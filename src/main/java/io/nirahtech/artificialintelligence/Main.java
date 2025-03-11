package io.nirahtech.artificialintelligence;

import io.nirahtech.artificialintelligence.neuronalnetwork.NeuronalNetwork;
import io.nirahtech.artificialintelligence.neuronalnetwork.NeuronalNetworkBuilder;
import io.nirahtech.artificialintelligence.neuronalnetwork.mlp.FeedForwardMultiLayerPerceptronNeuronalNetwork;
import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.Tokenizer;
import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.Transformer;
import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.bert.BidirectionalEncoderRepresentationsTransformer;

public class Main {
    public static void main(String[] args) {
        // // Exemple: réseau pour le problème XOR (2 entrées, 1 couche cachée de 2 neurones, 1 sortie)
        // NeuronalNetworkBuilder builder = FeedForwardMultiLayerPerceptronNeuronalNetwork.builder();
        // builder.inputLayerSize(2);
        // builder.addHiddenLayer(6);
        // builder.outputLayerSize(1);
        // builder.learningRate(0.1);
        
        // NeuronalNetwork reseau = builder.build();
        
        // // Données d'entraînement XOR
        // double[][] donnees = {
        //     {0, 0},
        //     {0, 1},
        //     {1, 0},
        //     {1, 1}
        // };
        
        // double[][] sortiesAttendues = {
        //     {1},
        //     {0},
        //     {0},
        //     {1}
        // };
        
        // // Entraîner le réseau
        // reseau.train(donnees, sortiesAttendues, 100_000, 0.001);
        
        // // Tester le réseau
        // System.out.println("Tests après entraînement:");
        // for (int i = 0; i < donnees.length; i++) {
        //     double[] sorties = reseau.evaluate(donnees[i]);
        //     System.out.println(donnees[i][0] + " XOR " + donnees[i][1] + " = " + sorties[0]);
        // }
        Tokenizer tokenizer = Tokenizer.getInstance();
        BidirectionalEncoderRepresentationsTransformer bert = BidirectionalEncoderRepresentationsTransformer.builder().build();
        double[] tokens1 = mapIntArrayToDoubleArray(tokenizer.tokenize("Hello everybody"));
        double[] tokens2 = mapIntArrayToDoubleArray(tokenizer.tokenize("My name is nicolas metivier"));
        double[] tokens3 = mapIntArrayToDoubleArray(tokenizer.tokenize("Nice to meet you"));
        double[] tokens4 = mapIntArrayToDoubleArray(tokenizer.tokenize("How are you"));
        double[] tokens5 = mapIntArrayToDoubleArray(tokenizer.tokenize("Today i was working on a project"));
        double[] tokens6 = mapIntArrayToDoubleArray(tokenizer.tokenize("I've develop many AI algorithms"));
        
        double[][] batchInput = {
            tokens1,
            tokens2,
            tokens3,
            tokens4,
            tokens5,
            tokens6,
        };

        double[][] batchLabels = {
            tokens1,
            tokens2,
            tokens3,
            tokens4,
            tokens5,
            tokens6,
        };
        bert.train(batchInput, batchLabels);
    }

    private static double[] mapIntArrayToDoubleArray(int[] array) {
        double[] doubleArray = new double[array.length];
        for (int i = 0; i < array.length; i++) {
            doubleArray[i] = array[i];
        }
        return doubleArray;
    }
}