package io.nirahtech.artificialintelligence;

import io.nirahtech.artificialintelligence.neuralnetwork.NeuralNetwork;
import io.nirahtech.artificialintelligence.neuralnetwork.NeuralNetworkFactory;
import io.nirahtech.artificialintelligence.neuralnetwork.mlp.FeedForwardMultiLayerPerceptronNeuralNetwork;
import io.nirahtech.artificialintelligence.neuralnetwork.mlp.MLPBuilder;
import io.nirahtech.artificialintelligence.utils.Log;

public class Main {
    public static void main(String[] args) {
        Log.info("Starting the Main application.");
        // Exemple: réseau pour le problème XOR (2 entrées, 1 couche cachée de 2 neurones, 1 sortie)
        MLPBuilder builder = NeuralNetworkFactory.multiLayerPerceptron();
        builder.inputLayerSize(2);
        builder.addHiddenLayer(6);
        builder.outputLayerSize(1);
        builder.learningRate(0.1);
        
        NeuralNetwork reseau = builder.build();
        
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







        // Log.info("Initializing Tokenizer.");
        // Tokenizer tokenizer = Tokenizer.getInstance();
        // Log.info("Tokenizer initialized.");
        
        // Log.info("Building BidirectionalEncoderRepresentationsTransformer (BERT).");
        // BidirectionalEncoderRepresentationsTransformer bert = BidirectionalEncoderRepresentationsTransformer.builder()
        //         .hiddenSize(512)
        //         .numLayers(8)  
        //         .build();
        // Log.info("BidirectionalEncoderRepresentationsTransformer (BERT) built.");

        // Log.info("Tokenizing input sentences.");
        // double[] tokens1 = mapIntArrayToDoubleArray(tokenizer.tokenize("Hello everybody"));
        // double[] tokens2 = mapIntArrayToDoubleArray(tokenizer.tokenize("My name is nicolas metivier"));
        // double[] tokens3 = mapIntArrayToDoubleArray(tokenizer.tokenize("Nice to meet you"));
        // double[] tokens4 = mapIntArrayToDoubleArray(tokenizer.tokenize("How are you"));
        // double[] tokens5 = mapIntArrayToDoubleArray(tokenizer.tokenize("Today i was working on a project"));
        // double[] tokens6 = mapIntArrayToDoubleArray(tokenizer.tokenize("I've develop many AI algorithms"));
        // Log.info("Sentences tokenized.");

        // Log.info("Creating batch input and labels.");
        // double[][] batchInput = {
        //     tokens1,
        //     tokens2,
        //     tokens3,
        //     tokens4,
        //     tokens5,
        //     tokens6,
        // };

        // double[][] batchLabels = {
        //     tokens1,
        //     tokens2,
        //     tokens3,
        //     tokens4,
        //     tokens5,
        //     tokens6,
        // };
        // Log.info("Batch input and labels created.");

        // Log.info("Starting BERT training.");
        // try {
        //     bert.train(batchInput, batchLabels);
        //      Log.info("BERT training completed.");
        // } catch (Exception e) {
        //     Log.error("An error occurred during BERT training.", e);
        // }
       
        // Log.info("Main application finished.");

    }

    private static double[] mapIntArrayToDoubleArray(int[] array) {
        Log.debug("Mapping int array to double array. Array length: " + array.length);
        double[] doubleArray = new double[array.length];
        for (int i = 0; i < array.length; i++) {
            doubleArray[i] = array[i];
        }
        Log.debug("Mapping completed.");
        return doubleArray;
    }
}
