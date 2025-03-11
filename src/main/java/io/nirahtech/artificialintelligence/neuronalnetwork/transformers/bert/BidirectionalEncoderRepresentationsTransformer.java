package io.nirahtech.artificialintelligence.neuronalnetwork.transformers.bert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.Matrix;
import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.Tokenizer;
import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.Transformer;
import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.TransformerLayer;
import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.bert.Masking.MaskedToken;
import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.optimizers.AdamOptimizer;

public class BidirectionalEncoderRepresentationsTransformer implements Transformer {

    private final Tokenizer tokenizer;
    private final List<TransformerLayer> layers;
    private final int hiddenSize;
    private final int numLayers;
    private final AdamOptimizer optimizer;
    private final Random random;
    private final Matrix outputWeights;
    private final Matrix outputBiases;
    private final int vocabSize;

    public BidirectionalEncoderRepresentationsTransformer(int numAttentionHeads, int hiddenSize, int numLayers, double learningRate, double beta1, double beta2, double epsilon) {
        this.tokenizer = Tokenizer.getInstance();
        this.layers = new ArrayList<>();
        this.hiddenSize = hiddenSize;
        this.numLayers = numLayers;
        this.optimizer = new AdamOptimizer(learningRate, beta1, beta2, epsilon);
        this.random = new Random();
        this.vocabSize = tokenizer.getVocabSize();
        
        System.out.println("BERT Constructor");
        // Initialize Transformer layers
        for (int i = 0; i < this.numLayers; i++) {
            System.out.println("Adding layer");
            layers.add(new TransformerLayer(numAttentionHeads, hiddenSize));
        }
        System.out.println("Init");

        // Initialize output layer parameters
        this.outputWeights = Matrix.random(hiddenSize, vocabSize);
        this.outputBiases = new Matrix(1, vocabSize);
    }

    @Override
    public double[] encode(double[] input) {
        // Convert input to token matrix
        int[] tokens = Arrays.stream(input).mapToInt(d -> (int) d).toArray();
        Matrix tokenMatrix = createTokenMatrix(tokens);

        // Apply Transformer layers
        Matrix output = tokenMatrix;
        for (TransformerLayer layer : layers) {
            double[][] data = layer.apply(output.getData());
            output = new Matrix(data);
        }
        
        return output.toVector();
    }

    private Matrix createTokenMatrix(int[] tokens) {
        double[][] tokenMatrixData = new double[tokens.length][hiddenSize];
        for (int i = 0; i < tokens.length; i++) {
            for (int j = 0; j < hiddenSize; j++) {
                tokenMatrixData[i][j] = random.nextGaussian() * 0.01; // Random values for example
            }
        }
        return Matrix.fromArray(tokenMatrixData);
    }

    @Override
    public double[] decode(double[] input) {
        // Apply output layer to get probabilities over vocabulary
        Matrix inputMatrix = Matrix.fromVector(input, 1, input.length);
        Matrix logits = inputMatrix.multiply(outputWeights).add(outputBiases);
        return softmax(logits.toVector());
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
        // Convert inputs to list of token sequences
        List<int[]> inputSequences = new ArrayList<>();
        for (double[] input : batchInput) {
            inputSequences.add(Arrays.stream(input).mapToInt(d -> (int) d).toArray());
        }
        
        List<int[]> labelsSequences = new ArrayList<>();
        for (double[] label : batchLabels) {
            labelsSequences.add(Arrays.stream(label).mapToInt(d -> (int) d).toArray());
        }

        // Iterate over each sequence in the batch
        for (int i = 0; i < inputSequences.size(); i++) {
            int[] inputSequence = inputSequences.get(i);
            int[] labelsSequence = labelsSequences.get(i);

            // Apply masking
            MaskedToken maskedToken = Masking.maskTokens(inputSequence, tokenizer);
            int[] maskedInput = maskedToken.maskedTokens;
            List<Integer> maskedLabels = maskedToken.labels;
            List<Integer> maskedPositions = maskedToken.positions;

            // Encode the masked sequence
            double[] encoded = encode(Arrays.stream(maskedInput).asDoubleStream().toArray());
            Matrix encodedMatrix = Matrix.fromVector(encoded, maskedInput.length, hiddenSize);

            // For each masked token, predict the original token
            for (int j = 0; j < maskedLabels.size(); j++) {
                int maskedLabel = maskedLabels.get(j);
                int maskedPosition = maskedPositions.get(j);

                // Extract the masked token representation from encoding
                double[] tokenVector = new double[hiddenSize];
                for (int k = 0; k < hiddenSize; k++) {
                    tokenVector[k] = encodedMatrix.get(maskedPosition, k);
                }
                Matrix tokenMatrix = Matrix.fromVector(tokenVector, 1, hiddenSize);

                // Prediction and loss calculation
                double[] predictedLogits = decode(tokenVector);
                double[] labelVector = new double[vocabSize];
                labelVector[maskedLabel] = 1.0; // One-hot encoding for correct token
                Matrix labelMatrix = Matrix.fromVector(labelVector, 1, vocabSize);
                
                double loss = computeLoss(predictedLogits, labelVector);

                // Calculate gradients
                double[] outputGradient = computeGradient(predictedLogits, labelVector);
                Matrix outputGradientMatrix = Matrix.fromVector(outputGradient, 1, vocabSize);

                // Update output layer weights and biases
                updateOutputLayer(outputGradientMatrix, tokenMatrix);

                // Backpropagation through Transformer layers
                backpropagate(outputGradientMatrix, tokenMatrix, maskedInput, maskedPosition);

                System.out.println("Loss: " + loss + " for masked token: " + maskedLabel + " at position: " + maskedPosition);
            }
        }
    }
    
    private void backpropagate(Matrix outputGradient, Matrix predictedToken, int[] maskedInput, int maskedPosition) {
        // Create an input for the first layer
        Matrix previousLayerOutput = createTokenMatrix(maskedInput);
        
        // Backpropagate through Transformer layers
        Matrix layerGradient = outputGradient;
        
        for (int layerIndex = numLayers - 1; layerIndex >= 0; layerIndex--) {
            TransformerLayer layer = layers.get(layerIndex);
            
            // Create gradient matrix for all positions
            Matrix fullGradientMatrix = new Matrix(maskedInput.length, hiddenSize);
            
            // Set gradient only for masked position
            for (int j = 0; j < hiddenSize; j++) {
                fullGradientMatrix.set(maskedPosition, j, layerGradient.get(0, j));
            }
            
            // Calculate gradient
            double[][] gradient = layer.backpropagate(fullGradientMatrix.getData(), previousLayerOutput.getData());
            previousLayerOutput = new Matrix(gradient);
        }
    }

    private void updateOutputLayer(Matrix outputGradient, Matrix predictedToken) {
        // Calculate weight gradients
        Matrix weightGradient = predictedToken.transpose().multiply(outputGradient);
        
        // Update weights and biases
        for (int i = 0; i < hiddenSize; i++) {
            for (int j = 0; j < vocabSize; j++) {
                outputWeights.getData()[i][j] -= optimizer.getLearningRate() * weightGradient.get(i, j);
            }
        }
        
        for (int j = 0; j < vocabSize; j++) {
            outputBiases.getData()[0][j] -= optimizer.getLearningRate() * outputGradient.get(0, j);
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

    // Builder class for BidirectionalEncoderRepresentationsTransformer
    public static class Builder {
        private int numAttentionHeads = 8;
        private int hiddenSize = 768;
        private int numLayers = 12;
        private double learningRate = 0.001;
        private double beta1 = 0.9;
        private double beta2 = 0.999;
        private double epsilon = 1e-8;

        public Builder numAttentionHeads(int numAttentionHeads) {
            this.numAttentionHeads = numAttentionHeads;
            return this;
        }

        public Builder hiddenSize(int hiddenSize) {
            this.hiddenSize = hiddenSize;
            return this;
        }

        public Builder numLayers(int numLayers) {
            this.numLayers = numLayers;
            return this;
        }

        public Builder learningRate(double learningRate) {
            this.learningRate = learningRate;
            return this;
        }

        public Builder beta1(double beta1) {
            this.beta1 = beta1;
            return this;
        }

        public Builder beta2(double beta2) {
            this.beta2 = beta2;
            return this;
        }

        public Builder epsilon(double epsilon) {
            this.epsilon = epsilon;
            return this;
        }

        public BidirectionalEncoderRepresentationsTransformer build() {
            return new BidirectionalEncoderRepresentationsTransformer(
                numAttentionHeads, hiddenSize, numLayers, learningRate, beta1, beta2, epsilon
            );
        }
    }
}