package io.nirahtech.artificialintelligence;

import javax.swing.JFrame;

import io.nirahtech.artificialintelligence.neuralnetwork.NeuralNetwork;
import io.nirahtech.artificialintelligence.neuralnetwork.NeuralNetworkFactory;
import io.nirahtech.artificialintelligence.neuralnetwork.functions.ActivationFunctions;
import io.nirahtech.artificialintelligence.neuralnetwork.mlp.MLPBuilder;
import io.nirahtech.artificialintelligence.utils.Log;

public class MlpProgram {

    public static void main(String[] args) {
        Log.info("Starting the Main application.");
        // Exemple: réseau pour le problème XOR (2 entrées, 1 couche cachée de 2 neurones, 1 sortie)
        MLPBuilder builder = NeuralNetworkFactory.multiLayerPerceptron();

        builder.inputLayerSize(2);
        builder.addHiddenLayer(6, ActivationFunctions.RELU.getFunction());
        builder.addHiddenLayer(2, ActivationFunctions.RELU.getFunction());
        builder.addHiddenLayer(8, ActivationFunctions.RELU.getFunction());
        builder.outputLayerSize(1, ActivationFunctions.SIGMOIDE.getFunction());
        
        builder.learningRate(0.1);
        // builder.learningRate(0.01);
        
        NeuralNetwork reseau = builder.build();
        
        // Données d'entraînement XOR
        double[][] inputsData = {
            {0, 0},
            {0, 1},
            {1, 0},
            {1, 1}
        };
        
        double[][] expectedOutputs = {
            {1},
            {0},
            {0},
            {1}
        };
        
        // Entraîner le réseau
        reseau.train(inputsData, expectedOutputs, 100_000, 0.001);
        
        // Tester le réseau
        System.out.println("Tests après entraînement:");
        for (int i = 0; i < inputsData.length; i++) {
            double[] sorties = reseau.evaluate(inputsData[i]);
            System.out.println(inputsData[i][0] + " XOR " + inputsData[i][1] + " = " + sorties[0]);
        }

        // Créer la fenêtre principale
        JFrame frame = new JFrame("Réseau de Neurones");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);

        // Ajouter le panneau de visualisation
        frame.add(new NeuralNetworkVisualizer(reseau));
        frame.setVisible(true);

    }
}
