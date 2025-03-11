package io.nirahtech.artificialintelligence.neuronalnetwork.transformers.bert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.Tokenizer;
import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.Transformer;
import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.TransformerLayer;
import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.bert.Masking.MaskedToken;
import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.optimizers.AdamOptimizer;
import io.nirahtech.artificialintelligence.utils.MatrixUtils;

public class BidirectionalEncoderRepresentationsTransformer implements Transformer {

    private final Tokenizer tokenizer;
    private final List<TransformerLayer> layers;
    private final int hiddenSize;
    private final int numLayers;
    private final AdamOptimizer optimizer;
    private final Random random;
    private final double[][] outputWeights;
    private final double[] outputBiases;
    private final int vocabSize;

    public BidirectionalEncoderRepresentationsTransformer(int numAttentionHeads, int hiddenSize, int numLayers, double learningRate, double beta1, double beta2, double epsilon) {
        this.tokenizer = Tokenizer.getInstance();
        this.layers = new ArrayList<>();
        this.hiddenSize = hiddenSize;
        this.numLayers = numLayers;
        this.optimizer = new AdamOptimizer(learningRate, beta1, beta2, epsilon);
        this.random = new Random();
        this.vocabSize = tokenizer.getVocabSize();
        // Initialisation des couches Transformer
        for (int i = 0; i < numLayers; i++) {
            layers.add(new TransformerLayer(numAttentionHeads, hiddenSize));
        }

        this.outputWeights = new double[hiddenSize][vocabSize];
        this.outputBiases = new double[vocabSize];
        initializeOutputLayerParameters();
    }

    private void initializeOutputLayerParameters() {
        for (int i = 0; i < hiddenSize; i++) {
            for (int j = 0; j < vocabSize; j++) {
                outputWeights[i][j] = random.nextGaussian() * 0.01;
            }
        }
        for (int i = 0; i < vocabSize; i++) {
            outputBiases[i] = 0;
        }
    }

    @Override
    public double[] encode(double[] input) {
        // Convertir l'entrée en une matrice de token
        int[] tokens = Arrays.stream(input).mapToInt(d -> (int) d).toArray();
        double[][] tokenMatrix = createTokenMatrix(tokens);

        // Appliquer les couches Transformer
        double[][] output = tokenMatrix;
        for (TransformerLayer layer : layers) {
            output = layer.apply(output);
        }
        return MatrixUtils.matrixToVector(output);
    }

    private double[][] createTokenMatrix(int[] tokens) {
        double[][] tokenMatrix = new double[tokens.length][hiddenSize];
        for (int i = 0; i < tokens.length; i++) {
            for (int j = 0; j < hiddenSize; j++) {
                tokenMatrix[i][j] = random.nextGaussian() * 0.01; // Valeurs aléatoires pour l'exemple
            }
        }
        return tokenMatrix;
    }

    @Override
    public double[] decode(double[] input) {
        // Appliquer la couche de sortie pour obtenir les probabilités sur le vocabulaire
        double[] output = new double[vocabSize];
        for (int j = 0; j < vocabSize; j++) {
            double weightedSum = 0;
            for (int i = 0; i < hiddenSize; i++) {
                weightedSum += input[i] * outputWeights[i][j];
            }
            output[j] = weightedSum + outputBiases[j];
        }
        return softmax(output);
    }

    private double[] softmax(double[] scores) {
        double[] output = new double[scores.length];
        double max = Arrays.stream(scores).max().orElse(0);
        double sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += Math.exp(scores[i] - max);
        }
        for (int i = 0; i < scores.length; i++) {
            output[i] = Math.exp(scores[i] - max) / sum;
        }
        return output;
    }

    @Override
    public void train(double[][] batchInput, double[][] batchLabels) {
        // Convertir les inputs en liste de séquences de token
        List<int[]> inputSequences = new ArrayList<>();
        for (double[] input : batchInput) {
            inputSequences.add(Arrays.stream(input).mapToInt(d -> (int) d).toArray());
        }
        
        List<int[]> labelsSequences = new ArrayList<>();
        for (double[] label : batchLabels) {
            labelsSequences.add(Arrays.stream(label).mapToInt(d -> (int) d).toArray());
        }

        // Itérer sur chaque séquence dans le lot
        for (int i = 0; i < inputSequences.size(); i++) {
            int[] inputSequence = inputSequences.get(i);
            int[] labelsSequence = labelsSequences.get(i);

            // Appliquer le masquage
            MaskedToken maskedToken = Masking.maskTokens(inputSequence, tokenizer);
            int[] maskedInput = maskedToken.maskedTokens;
            List<Integer> maskedLabels = maskedToken.labels;
            List<Integer> maskedPositions = maskedToken.positions;

            // Encoder la séquence masquée
            double[] encoded = encode(Arrays.stream(maskedInput).asDoubleStream().toArray());

            // Pour chaque token masqué, prédire le token d'origine
            for (int j = 0; j < maskedLabels.size(); j++) {
                int maskedLabel = maskedLabels.get(j);
                int maskedPosition = maskedPositions.get(j);

                // Extraire la représentation du token masqué dans l'encodage
                double[] predictedToken = new double[hiddenSize];
                System.arraycopy(encoded, maskedPosition * hiddenSize, predictedToken, 0, hiddenSize);

                // Prédiction et calcul de la perte
                double[] predictedLogits = decode(predictedToken);
                double[] labelVector = new double[vocabSize];
                labelVector[maskedLabel] = 1.0; // One-hot encoding pour le token correct
                double loss = computeLoss(predictedLogits, labelVector);

                // Calcul des gradients
                double[] outputGradient = computeGradient(predictedLogits, labelVector);

                // Mettre à jour les poids et les biais de la couche de sortie
                updateOutputLayer(outputGradient, predictedToken);

                // Retropropagation à travers les couches Transformer
                backpropagate(outputGradient, predictedToken,maskedInput, maskedPosition);

                System.out.println("Loss: " + loss + " for masked token : " + maskedLabel + " at position : " + maskedPosition);
            }
        }
    }
    
    private void backpropagate(double[] outputGradient, double[] predictedToken, int[] maskedInput, int maskedPosition){
        // Rétropropagation à travers les couches Transformer
        double[] layerGradient = outputGradient;
        //Créer un input pour la première couche
        double[][] previousLayerOutput = new double[maskedInput.length][hiddenSize];
         for (int i = 0; i < maskedInput.length; i++) {
            for (int j = 0; j < hiddenSize; j++) {
                previousLayerOutput[i][j] = random.nextGaussian() * 0.01; // Valeurs aléatoires pour l'exemple
            }
        }
        
        for (int layerIndex = numLayers - 1; layerIndex >= 0; layerIndex--) {
            TransformerLayer layer = layers.get(layerIndex);
            // Convertir le layerGradient en double[][]
            double[][] layerGradientMatrix = new double[previousLayerOutput.length][hiddenSize];
             for (int i = 0; i < previousLayerOutput.length; i++) {
                for (int j = 0; j < hiddenSize; j++) {
                    layerGradientMatrix[i][j] = layerGradient[j];
                }
            }
            // Calcul du gradient
            previousLayerOutput = layer.backpropagate(layerGradientMatrix, previousLayerOutput);
           
        }
    }


    private void updateOutputLayer(double[] outputGradient, double[] predictedToken) {
        // Mettre à jour les poids de la couche de sortie
        for (int i = 0; i < hiddenSize; i++) {
            for (int j = 0; j < vocabSize; j++) {
                double weightGradient = outputGradient[j] * predictedToken[i];
                outputWeights[i][j] -= optimizer.getLearningRate() * weightGradient;
            }
        }
        // Mettre à jour les biais de la couche de sortie
        for (int j = 0; j < vocabSize; j++) {
            outputBiases[j] -= optimizer.getLearningRate() * outputGradient[j];
        }
    }

    private double computeLoss(double[] predictedLogits, double[] labelVector) {
        double loss = 0;
        for (int i = 0; i < predictedLogits.length; i++) {
            loss += labelVector[i] * Math.log(predictedLogits[i] + 1e-10); // Cross-entropy
        }
        return -loss;
    }

    private double[] computeGradient(double[] predictedLogits, double[] labelVector) {
        double[] gradient = new double[predictedLogits.length];
        for (int i = 0; i < predictedLogits.length; i++) {
            gradient[i] = predictedLogits[i] - labelVector[i];
        }
        return gradient;
    }

    public static Builder builder() {
        return new Builder();
    }

}
