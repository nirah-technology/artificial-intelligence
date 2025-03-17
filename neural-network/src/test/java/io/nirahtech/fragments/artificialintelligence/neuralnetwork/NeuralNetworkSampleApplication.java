package io.nirahtech.fragments.artificialintelligence.neuralnetwork;

import java.io.Console;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.logging.Logger;

import javax.swing.JFrame;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.ActivationFunctions;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.mlp.MLPBuilder;

public class NeuralNetworkSampleApplication {
    private static final Logger LOGGER = Logger.getLogger(NeuralNetworkSampleApplication.class.getName());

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
        
        int totalNeuronsPerLayer = 6;
        builder.inputLayerSize(2);

        for (int i = 0; i < 1; i++) {
            builder.addHiddenLayer(totalNeuronsPerLayer, ActivationFunctions.TANH.getFunction());
        }

        builder.outputLayerSize(1, ActivationFunctions.SIGMOID.getFunction());
        builder.learningRate(0.1);
        // builder.learningRate(0.01);
        NeuralNetwork reseau = builder.build();
        System.out.println(reseau.countParameters());
        
        // Données d'entraînement XOR
        List<double[]> inputs = new ArrayList<>();
        List<double[]> expectedOutputs = new ArrayList<>();
        final int min = 0;
        final int max = 5;
        for (int i = 0; i < 1_000; i++) {
            int x = ThreadLocalRandom.current().nextInt(min, max + 1);
            int y = ThreadLocalRandom.current().nextInt(min, max + 1);
            int output = (x == y) ? 0 : 1;
            inputs.add(new double[] {x, y});
            expectedOutputs.add(new double[] {output});
        }
        double[][] inputsData = inputs.toArray(new double[0][0]);
        double[][] outputs = expectedOutputs.toArray(new double[0][0]);
        
        // Entraîner le réseau
        reseau.train(inputsData, outputs, 100_000, 0.001);
        
        long memApres = getUsedMemory();
        float memoryUsedInBytes = memApres - memAvant;
        float memoryUsedInMegaOctets = (memoryUsedInBytes / (1024 * 1024));
        System.out.println("Mémoire utilisée par le MLP : " + memoryUsedInBytes + " bytes");
        System.out.println(String.format("Mémoire utilisée par le MLP : %s mo", memoryUsedInMegaOctets));


        // Tester le réseau
        System.out.println("Tests après entraînement:");

        // Créer la fenêtre principale
        JFrame frame = new JFrame("Réseau de Neurones");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);

        // Ajouter le panneau de visualisation
        frame.add(new NeuralNetworkVisualizer(reseau));
        frame.setVisible(true);

        while (true) {
            Console console = System.console();
            System.out.print("X: ");
            String x = console.readLine();
            System.out.print("Y: ");
            String y = console.readLine();
    
            double xd = Double.parseDouble(x);
            double yd = Double.parseDouble(y);
    
            List.of(reseau.evaluate(new double[] {xd, yd})).forEach(d -> System.out.println("Probability: " + d[0]));
        }

    }
}
