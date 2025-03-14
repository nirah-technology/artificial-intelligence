package io.nirahtech.fragments.artificialintelligence.nlp.word2vec;

import java.util.List;
import java.util.Map;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.NeuralNetwork;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.NeuralNetworkFactory;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.ActivationFunctions;
import io.nirahtech.fragments.artificialintelligence.neuralnetwork.mlp.MLPBuilder;

public class SkipGramModel {
    private NeuralNetwork network;
    private final int contextSize;  // Taille de la fenêtre contextuelle
    private final Map<String, Integer> wordToIndex;
    private final Map<Integer, String> indexToWord;
    private final int embeddingSize;

    public SkipGramModel(int embeddingSize, int contextSize, Map<String, Integer> wordToIndex, Map<Integer, String> indexToWord) {
        this.embeddingSize = embeddingSize;
        this.contextSize = contextSize;
        this.wordToIndex = wordToIndex;
        this.indexToWord = indexToWord;
        this.network = createMLP();
    }

    private NeuralNetwork createMLP() {
        MLPBuilder builder = NeuralNetworkFactory.multiLayerPerceptron();
        builder.inputLayerSize(wordToIndex.size()); // Le nombre de mots dans le vocabulaire
        builder.addHiddenLayer(embeddingSize, ActivationFunctions.TANH.getFunction()); // Taille de l'embedding
        builder.outputLayerSize(wordToIndex.size(), ActivationFunctions.SOFTMAX.getFunction()); // Chaque mot a une probabilité d'apparaître
        builder.learningRate(0.1);
        return builder.build();
    }

    public void train(List<String[]> corpus) {
        // On va entraîner le modèle en générant des paires (mot central, mot contextuel)
        for (String[] sentence : corpus) {
            for (int i = 0; i < sentence.length; i++) {
                String centralWord = sentence[i];
                int centralWordIndex = wordToIndex.get(centralWord);

                for (int j = Math.max(0, i - contextSize); j < Math.min(sentence.length, i + contextSize + 1); j++) {
                    if (i != j) {
                        String contextWord = sentence[j];
                        int contextWordIndex = wordToIndex.get(contextWord);

                        // Entraîner le modèle avec l'entrée centralWord et la sortie contextWord
                        trainSkipGram(centralWordIndex, contextWordIndex);
                    }
                }
            }
        }
    }

    private void trainSkipGram(int centralWordIndex, int contextWordIndex) {
        // // Créer un vecteur d'entrée avec des zéros, sauf pour le mot central
        // double[][] input = new double[1][wordToIndex.size()];
        // input[centralWordIndex] = 1;

        // // Entraîner le modèle en utilisant les données d'entrée et la sortie attendue
        // double[][] expectedOutput = new double[wordToIndex.size()];
        // expectedOutput[contextWordIndex] = 1;

        // network.train(input, expectedOutput);
    }

    public double[] predict(String word) {
        // // Prédire les mots contextuels pour un mot donné
        // int wordIndex = wordToIndex.get(word);
        // double[] input = new double[wordToIndex.size()];
        // input[wordIndex] = 1;
        // return network.predict(input);
        return null;
    }

    public Map<String, Integer> getWordToIndex() {
        return wordToIndex;
    }

    public Map<Integer, String> getIndexToWord() {
        return indexToWord;
    }
}
