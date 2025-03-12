package io.nirahtech.artificialintelligence;

import io.nirahtech.artificialintelligence.neuralnetwork.NeuralNetwork;
import io.nirahtech.artificialintelligence.neuralnetwork.NeuralNetworkFactory;
import io.nirahtech.artificialintelligence.neuralnetwork.functions.ActivationFunctions;
import io.nirahtech.artificialintelligence.neuralnetwork.mlp.FeedForwardMultiLayerPerceptronNeuralNetwork;
import io.nirahtech.artificialintelligence.neuralnetwork.mlp.MLPBuilder;
import io.nirahtech.artificialintelligence.utils.Log;

public class Main {

    private static double[][] generateHouses(int size) {
        double[][] data = new double[size][];
        // Génération des données
        for (int i = 0; i < size; i++) {
            double surface = Math.random() * (250 - 50) + 50;  // Surface entre 50 et 250 m²
            int chambres = (int)(Math.random() * (7 - 1)) + 1;  // Nombre de chambres entre 1 et 6
            int sallesDeBain = (int)(Math.random() * (4 - 1)) + 1;  // Nombre de salles de bain entre 1 et 3
            int age = (int)(Math.random() * (100 - 1)) + 1;  // Âge de la maison entre 1 et 100 ans
            double proximiteTransports = Math.random() * 10;  // Distance aux transports (en km)
            double criminalite = Math.random() * 10;  // Taux de criminalité (0 à 10)
            double proximiteEcoles = Math.random() * 5;  // Distance aux écoles (en km)
            double proximiteCommerces = Math.random() * 5;  // Distance aux commerces (en km)
            double revenuQuartier = Math.random() * (5000 - 1000) + 1000;  // Revenu moyen dans le quartier

            data[i] = new double[] {surface, chambres, sallesDeBain, age, proximiteTransports, criminalite,
                                    proximiteEcoles, proximiteCommerces, revenuQuartier};
            // Affichage des données sous le format {x1, x2, ..., xn, y}
        }
        return data;
    }

    private static double[][] generatePrices(double[][] houses) {
        double[][] data = new double[houses.length][2];
        for (int j = 0; j < data.length; j++) {
            double[] house = houses[j];
            double surface = house[0];  // Surface entre 50 et 250 m²
            double chambres = house[1];  // Nombre de chambres entre 1 et 6
            double sallesDeBain = house[2];  // Nombre de salles de bain entre 1 et 3
            double age = house[3];  // Âge de la maison entre 1 et 100 ans
            double proximiteTransports = house[4];  // Distance aux transports (en km)
            double criminalite = house[5];  // Taux de criminalité (0 à 10)
            double proximiteEcoles = house[6];  // Distance aux écoles (en km)
            double proximiteCommerces = house[7];  // Distance aux commerces (en km)
            double revenuQuartier = house[8];  // Revenu moyen dans le quartier

            double prix = 1000 * surface + 5000 * chambres + 3000 * sallesDeBain - 200 * age
                        - 1000 * proximiteTransports - 1500 * criminalite - 2000 * proximiteEcoles
                        - 1000 * proximiteCommerces + 50 * revenuQuartier;
            prix += Math.random() * 40000 - 20000;  // Bruit aléatoire entre -20000 et 20000
            data[j] = new double[] {prix};
        }
        return data;
    }

    public static void main(String[] args) {
        Log.info("Starting the Main application.");
        // Exemple: réseau pour le problème XOR (2 entrées, 1 couche cachée de 2 neurones, 1 sortie)
        MLPBuilder builder = NeuralNetworkFactory.multiLayerPerceptron();

        builder.inputLayerSize(2);
        builder.addHiddenLayer(6, ActivationFunctions.RELU.getFunction());
        builder.outputLayerSize(1, ActivationFunctions.SIGMOIDE.getFunction());
        
        // builder.featuresSize(9);
        // builder.inputLayerSize(9);
        // builder.addHiddenLayer(18);
        // builder.addHiddenLayer(12);         // Deuxième couche cachée (12 neurones)
        // builder.addHiddenLayer(8);          // Troisième couche cachée (8 neurones)
        // builder.outputLayerSize(1);

        builder.learningRate(0.1);
        // builder.learningRate(0.01);
        
        NeuralNetwork reseau = builder.build();
        
        // Données d'entraînement XOR
        double[][] donnees = {
            {0, 0},
            {0, 1},
            {1, 0},
            {1, 1}
        };

        // donnees = generateHouses(500);
        
        double[][] sortiesAttendues = {
            {1},
            {0},
            {0},
            {1}
        };
        // sortiesAttendues = generatePrices(donnees);
        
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
