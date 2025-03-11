package io.nirahtech.artificialintelligence.neuronalnetwork.transformers.gpt;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GPTGenerator {

    private TransformerBlock transformerBlock;
    private int vocabSize;
    private List<String> vocab;

    public GPTGenerator(int inputDim, int outputDim, int numHeads, int vocabSize, int hiddenLayersSize,
            List<String> vocab) {
        this.transformerBlock = new TransformerBlock(inputDim, outputDim, numHeads, hiddenLayersSize);
        this.vocabSize = vocabSize;
        this.vocab = vocab;
    }

    public String generateText(double[] initialInput, int maxLength, double temperature, boolean greedy) {
        List<String> generatedText = new ArrayList<>();
        double[] currentInput = initialInput;

        for (int i = 0; i < maxLength; i++) {
            double[] output = transformerBlock.forward(currentInput);

            // Appliquer softmax sur la sortie pour obtenir des probabilités
            double[] probabilities = softmax(output, temperature);

            // Choisir le mot selon la stratégie (greedy ou échantillonnage)
            double predictedWord;
            if (greedy) {
                // Utiliser argMax pour obtenir le mot avec la probabilité la plus élevée
                predictedWord = argMax(probabilities);
            } else {
                // Utiliser l'échantillonnage avec softmax pour une sortie plus variée
                predictedWord = sampleFromProbabilities(probabilities);
            }

            // Vérification que l'indice est dans la plage valide [0, vocabSize-1]
            if (predictedWord < 0 || predictedWord >= vocabSize) {
                predictedWord = vocabSize - 1; // Si l'indice est hors de la plage, on prend le dernier mot
            }

            // Convertir l'indice en mot et ajouter à la sortie générée
            String word = vocab.get((int) predictedWord);
            generatedText.add(word);

            // Mise à jour de l'entrée avec le nouveau mot
            currentInput = updateInput(currentInput, predictedWord);
        }

        return String.join(" ", generatedText);
    }

    private double argMax(double[] array) {
        int maxIndex = 0;
        for (int i = 1; i < array.length; i++) {
            if (array[i] > array[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    private double[] updateInput(double[] input, double predictedWord) {
        // Mettre à jour l'entrée pour la prochaine prédiction (simplifiée)
        double[] updatedInput = new double[input.length + 1];
        System.arraycopy(input, 0, updatedInput, 0, input.length);
        updatedInput[input.length] = predictedWord;
        return updatedInput;
    }

    private double[] softmax(double[] input, double temperature) {
        double max = Double.NEGATIVE_INFINITY;
        for (double v : input) {
            max = Math.max(max, v);
        }

        double sum = 0.0;
        double[] softmaxResult = new double[input.length];
        for (int i = 0; i < input.length; i++) {
            softmaxResult[i] = Math.exp((input[i] - max) / temperature);
            sum += softmaxResult[i];
        }

        // Normalisation des scores de probabilité
        for (int i = 0; i < input.length; i++) {
            softmaxResult[i] /= sum;
        }

        return softmaxResult;
    }

    private double sampleFromProbabilities(double[] probabilities) {
        // Echantillonner à partir des probabilités avec une distribution aléatoire
        Random rand = new Random();
        double p = rand.nextDouble();
        double cumulativeProbability = 0.0;

        for (int i = 0; i < probabilities.length; i++) {
            cumulativeProbability += probabilities[i];
            if (p <= cumulativeProbability) {
                return i; // Retourner l'indice de l'échantillon choisi
            }
        }
        return probabilities.length - 1; // Retourner le dernier élément par défaut (cas de précision numérique)
    }

    // Fonction de tokenisation pour convertir le texte en indices
    public List<Integer> tokenize(String text) {
        String[] words = text.split("\\s+");
        List<Integer> tokenized = new ArrayList<>();

        for (String word : words) {
            Integer index = vocab.indexOf(word);
            if (index == -1) {
                index = vocab.indexOf("<UNK>"); // Index pour le mot inconnu
            }
            tokenized.add(index);
        }
        return tokenized;
    }

    // Fonction de détokenisation pour convertir les indices en texte
    public String detokenize(List<Integer> tokens) {
        StringBuilder text = new StringBuilder();
        for (Integer token : tokens) {
            if (token < vocab.size()) {
                text.append(vocab.get(token)).append(" ");
            }
        }
        return text.toString().trim();
    }

}
