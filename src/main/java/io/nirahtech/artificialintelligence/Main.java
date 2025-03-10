package io.nirahtech.artificialintelligence;

import io.nirahtech.artificialintelligence.neuronalnetwork.NeuronalNetwork;
import io.nirahtech.artificialintelligence.neuronalnetwork.functions.ActivationFunction;
import io.nirahtech.artificialintelligence.neuronalnetwork.functions.ActivationFunctions;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        final ActivationFunction activationFunction = ActivationFunctions.SIGMOIDE.getFunction();
        final NeuronalNetwork neuronalNetwork = NeuronalNetwork.builder()
                .withInputLayer(2, 3, activationFunction)
                .withOutputLayer(3, 1, activationFunction)
                .build();
        neuronalNetwork.evaluate(new double[] { 1 });
    }
}