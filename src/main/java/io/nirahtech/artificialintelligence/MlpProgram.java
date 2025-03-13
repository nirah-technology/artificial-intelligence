package io.nirahtech.artificialintelligence;

import java.util.logging.Logger;

import javax.swing.JFrame;

import io.nirahtech.artificialintelligence.neuralnetwork.NeuralNetwork;
import io.nirahtech.artificialintelligence.neuralnetwork.NeuralNetworkFactory;
import io.nirahtech.artificialintelligence.neuralnetwork.functions.ActivationFunctions;
import io.nirahtech.artificialintelligence.neuralnetwork.mlp.MLPBuilder;

public class MlpProgram {
    private static final Logger LOGGER = Logger.getLogger(MlpProgram.class.getName());

    private static long getUsedMemory() {
        Runtime runtime = Runtime.getRuntime();
        return runtime.totalMemory() - runtime.freeMemory();
    }

    private static void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {
        LOGGER.info("Starting the Main application.");

        // Forcer le garbage collector pour obtenir une mesure plus précise
        System.gc();
        pause(100); // Pause pour laisser le GC faire son travail

        // Mesure initiale de la RAM
        long memAvant = getUsedMemory();

        // Exemple: réseau pour le problème XOR (2 entrées, 1 couche cachée de 2 neurones, 1 sortie)
        MLPBuilder builder = NeuralNetworkFactory.multiLayerPerceptron();

        builder.inputLayerSize(2);
        builder.addHiddenLayer(6, ActivationFunctions.TANH.getFunction());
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
            {0},
            {1},
            {1},
            {0}
        };
        
        // Entraîner le réseau
        reseau.train(inputsData, expectedOutputs, 100_000, 0.001);
        
        long memApres = getUsedMemory();
        float memoryUsedInBytes = memApres - memAvant;
        float memoryUsedInMegaOctets = (memoryUsedInBytes / (1024 * 1024));
        System.out.println("Mémoire utilisée par le MLP : " + memoryUsedInBytes + " bytes");
        System.out.println(String.format("Mémoire utilisée par le MLP : %s mo", memoryUsedInMegaOctets));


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
