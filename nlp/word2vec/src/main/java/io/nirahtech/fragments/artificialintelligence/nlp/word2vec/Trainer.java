package io.nirahtech.fragments.artificialintelligence.nlp.word2vec;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.NeuralNetwork;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.NeuralNetworkFactory;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.ActivationFunctions;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.mlp.MLPBuilder;

public final class Trainer {
    private final NeuralNetwork model;
    private final Vocabulary vocabulary;
    
    public Trainer(final Vocabulary vocab) {
        this.vocabulary = vocab;
        this.model = initializeMLP();
    }
    
    private NeuralNetwork initializeMLP() {
        MLPBuilder builder = NeuralNetworkFactory.multiLayerPerceptron();
        builder.featuresSize(this.vocabulary.size()); // Le nombre de mots dans le vocabulaire
        builder.addHiddenLayer(50, ActivationFunctions.TANH.getFunction()); // Taille de l'embedding
        builder.outputLayerSize(this.vocabulary.size(), ActivationFunctions.SOFTMAX.getFunction()); // Chaque mot a une probabilité d'apparaître
        builder.learningRate(0.01);
        return builder.build();
    }

    public NeuralNetwork getModel() {
        return this.model;
    }
    
    public void train(double[][] inputs, double[][] expectedOutputs, int epochs) {
        for (int epoch = 0; epoch < epochs; epoch++) {
            this.model.train(inputs, expectedOutputs, epochs);
            System.out.println("Epoch " + (epoch + 1) + " completed.");
        }
    }
}
