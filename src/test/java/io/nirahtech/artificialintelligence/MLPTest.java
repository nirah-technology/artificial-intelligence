package io.nirahtech.artificialintelligence;

import io.nirahtech.artificialintelligence.neuralnetwork.NeuralNetwork;
import io.nirahtech.artificialintelligence.neuralnetwork.NeuralNetworkFactory;

public class MLPTest {

    public static void main(String[] args) {
        NeuralNetwork mlp = NeuralNetworkFactory.multiLayerPerceptron().build();
        
    }
}
