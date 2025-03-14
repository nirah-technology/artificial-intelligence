package io.nirahtech.fragments.artificialintelligence.nlp.bert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.logging.Logger;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.optimizers.AdamOptimizer;
import io.nirahtech.fragments.artificialintelligence.nlp.common.Masking;
import io.nirahtech.fragments.artificialintelligence.nlp.common.Masking.MaskedToken;
import io.nirahtech.fragments.artificialintelligence.nlp.common.Matrix;
import io.nirahtech.fragments.artificialintelligence.nlp.common.Tokenizer;
import io.nirahtech.fragments.artificialintelligence.nlp.common.Transformer;

public class BidirectionalEncoderRepresentationsTransformer implements Transformer {
    private static final Logger LOGGER = Logger.getLogger(BidirectionalEncoderRepresentationsTransformer.class.getName());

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
        LOGGER.info("Initializing BidirectionalEncoderRepresentationsTransformer (BERT) with:");
        LOGGER.info("  - numAttentionHeads: " + numAttentionHeads);
        LOGGER.info("  - hiddenSize: " + hiddenSize);
        LOGGER.info("  - numLayers: " + numLayers);
        LOGGER.info("  - learningRate: " + learningRate);
        LOGGER.info("  - beta1: " + beta1);
        LOGGER.info("  - beta2: " + beta2);
        LOGGER.info("  - epsilon: " + epsilon);

        this.tokenizer = Tokenizer.getInstance();
        this.layers = new ArrayList<>();
        this.hiddenSize = hiddenSize;
        this.numLayers = numLayers;
        this.optimizer = new AdamOptimizer(learningRate, beta1, beta2, epsilon);
        this.random = new Random();
        this.vocabSize = tokenizer.getVocabSize();
        
        LOGGER.fine("BERT Constructor - Start");
        // Initialize Transformer layers
        for (int i = 0; i < this.numLayers; i++) {
            LOGGER.finest("Adding layer: " + (i + 1) + " / " + this.numLayers);
            layers.add(new TransformerLayer(numAttentionHeads, hiddenSize));
        }
        LOGGER.finest("All layers added.");

        // Initialize output layer parameters
        this.outputWeights = Matrix.random(hiddenSize, vocabSize);
        this.outputBiases = new Matrix(1, vocabSize);
        LOGGER.fine("BERT Constructor - End");
        LOGGER.info("BidirectionalEncoderRepresentationsTransformer (BERT) initialized.");
    }

    @Override
    public double[] encode(double[] input) {
        LOGGER.fine("Encoding input sequence.");
        // Convert input to token matrix
        int[] tokens = Arrays.stream(input).mapToInt(d -> (int) d).toArray();
        LOGGER.finest("Input sequence tokenized. Number of tokens: " + tokens.length);
        Matrix tokenMatrix = createTokenMatrix(tokens);
        LOGGER.finest("Token matrix created with dimensions: [" + tokenMatrix.getRows() + "x" + tokenMatrix.getCols() + "]");

        // Apply Transformer layers
        Matrix output = tokenMatrix;
        LOGGER.finest("Applying Transformer layers.");
        for (int i = 0; i < layers.size(); i++) {
            LOGGER.finest("Applying layer: "+ (i+1) + "/" + layers.size());
            TransformerLayer layer = layers.get(i);
            double[][] data = layer.apply(output.getData());
            output = new Matrix(data);
             LOGGER.finest("Layer " + (i+1) + " applied.");
        }
        LOGGER.finest("All Transformer layers applied. Encoding completed.");
        
        return output.toVector();
    }

    private Matrix createTokenMatrix(int[] tokens) {
        LOGGER.fine("Creating token matrix with size: [" + tokens.length + "x" + hiddenSize + "].");
        double[][] tokenMatrixData = new double[tokens.length][hiddenSize];
        for (int i = 0; i < tokens.length; i++) {
            for (int j = 0; j < hiddenSize; j++) {
                tokenMatrixData[i][j] = random.nextGaussian() * 0.01; // Random values for example
            }
        }
        LOGGER.fine("Token matrix created.");
        return Matrix.fromArray(tokenMatrixData);
    }

    @Override
    public double[] decode(double[] input) {
        LOGGER.fine("Decoding input sequence.");
        // Apply output layer to get probabilities over vocabulary
        Matrix inputMatrix = Matrix.fromVector(input, 1, input.length);
        LOGGER.finest("Input matrix created with dimensions: [" + inputMatrix.getRows() + "x" + inputMatrix.getCols() + "]");
        
        Matrix logits = inputMatrix.multiply(outputWeights).add(outputBiases);
        LOGGER.finest("Logits calculated.");
        
        double[] result = softmax(logits.toVector());
        LOGGER.fine("Decoding completed.");
        return result;
    }

    private double[] softmax(double[] scores) {
        LOGGER.finest("Applying softmax.");
        double[] output = new double[scores.length];
        double max = Arrays.stream(scores).max().orElse(0);
        double sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += Math.exp(scores[i] - max);
        }
        for (int i = 0; i < scores.length; i++) {
            output[i] = Math.exp(scores[i] - max) / sum;
        }
        LOGGER.finest("Softmax applied.");
        return output;
    }

    @Override
    public void train(double[][] batchInput, double[][] batchLabels) {
        LOGGER.info("Starting training with a batch of size: " + batchInput.length);
        // Convert inputs to list of token sequences
        List<int[]> inputSequences = new ArrayList<>();
        for (double[] input : batchInput) {
            inputSequences.add(Arrays.stream(input).mapToInt(d -> (int) d).toArray());
        }
        LOGGER.finest("Batch input converted to token sequences. Number of sequences: " + inputSequences.size());
        
        List<int[]> labelsSequences = new ArrayList<>();
        for (double[] label : batchLabels) {
            labelsSequences.add(Arrays.stream(label).mapToInt(d -> (int) d).toArray());
        }
         LOGGER.finest("Batch labels converted to token sequences. Number of sequences: " + labelsSequences.size());

        // Iterate over each sequence in the batch
        for (int i = 0; i < inputSequences.size(); i++) {
             LOGGER.fine("Processing sequence: " + (i+1) + "/" + inputSequences.size());
            int[] inputSequence = inputSequences.get(i);
            int[] labelsSequence = labelsSequences.get(i);

            // Apply masking
            LOGGER.finest("Applying masking to input sequence.");
            MaskedToken maskedToken = Masking.maskTokens(inputSequence, tokenizer);
            int[] maskedInput = maskedToken.maskedTokens;
            List<Integer> maskedLabels = maskedToken.labels;
            List<Integer> maskedPositions = maskedToken.positions;
            LOGGER.finest("Masking applied. Number of masked tokens: " + maskedLabels.size());
            
            // Encode the masked sequence
             LOGGER.finest("Encoding the masked sequence.");
            double[] encoded = encode(Arrays.stream(maskedInput).asDoubleStream().toArray());
            Matrix encodedMatrix = Matrix.fromVector(encoded, maskedInput.length, hiddenSize);
            LOGGER.finest("Masked sequence encoded. Encoding matrix created with dimensions: [" + encodedMatrix.getRows() + "x" + encodedMatrix.getCols() + "]");

            // For each masked token, predict the original token
            LOGGER.fine("Predicting masked tokens.");
            for (int j = 0; j < maskedLabels.size(); j++) {
                 LOGGER.finest("Predicting masked token: " + (j+1) + "/" + maskedLabels.size());
                int maskedLabel = maskedLabels.get(j);
                int maskedPosition = maskedPositions.get(j);

                // Extract the masked token representation from encoding
                LOGGER.finest("Extracting token representation for masked token at position: " + maskedPosition);
                double[] tokenVector = new double[hiddenSize];
                for (int k = 0; k < hiddenSize; k++) {
                    tokenVector[k] = encodedMatrix.get(maskedPosition, k);
                }
                Matrix tokenMatrix = Matrix.fromVector(tokenVector, 1, hiddenSize);
                LOGGER.finest("Token vector extracted. Dimensions: [" + tokenMatrix.getRows() + "x" + tokenMatrix.getCols() + "]");
                // Prediction and loss calculation
                 LOGGER.finest("Decoding token vector to predict label.");
                double[] predictedLogits = decode(tokenVector);
                double[] labelVector = new double[vocabSize];
                labelVector[maskedLabel] = 1.0; // One-hot encoding for correct token
                Matrix labelMatrix = Matrix.fromVector(labelVector, 1, vocabSize);
                LOGGER.finest("Prediction completed.");
                
                double loss = computeLoss(predictedLogits, labelVector);

                // Calculate gradients
                LOGGER.finest("Calculating gradients.");
                double[] outputGradient = computeGradient(predictedLogits, labelVector);
                Matrix outputGradientMatrix = Matrix.fromVector(outputGradient, 1, vocabSize);
                LOGGER.finest("Gradients calculated.");

                // Update output layer weights and biases
                LOGGER.finest("Updating output layer.");
                updateOutputLayer(outputGradientMatrix, tokenMatrix);
                LOGGER.finest("Output layer updated.");

                // Backpropagation through Transformer layers
                LOGGER.finest("Starting backpropagation through Transformer layers.");
                backpropagate(outputGradientMatrix, tokenMatrix, maskedInput, maskedPosition);
                LOGGER.finest("Backpropagation completed.");

                 LOGGER.info("Loss: " + loss + " for masked token: " + maskedLabel + " at position: " + maskedPosition);
            }
             LOGGER.fine("Finished to process sequence: " + (i+1) + "/" + inputSequences.size());
        }
          LOGGER.info("Training completed.");
    }
    
    private void backpropagate(Matrix outputGradient, Matrix predictedToken, int[] maskedInput, int maskedPosition) {
        LOGGER.fine("Starting backpropagation for masked position: " + maskedPosition);
        // Create an input for the first layer
        LOGGER.finest("Creating input for the first layer.");
        Matrix previousLayerOutput = createTokenMatrix(maskedInput);
        LOGGER.finest("Input for the first layer created. Dimensions: [" + previousLayerOutput.getRows() + "x" + previousLayerOutput.getCols() + "]");
        
        // Backpropagate through Transformer layers
        Matrix layerGradient = outputGradient;
         LOGGER.finest("Starting backpropagation through Transformer layers.");
        for (int layerIndex = numLayers - 1; layerIndex >= 0; layerIndex--) {
             LOGGER.finest("Backpropagating through layer: " + (layerIndex + 1) + "/" + numLayers);
            TransformerLayer layer = layers.get(layerIndex);
            
            // Create gradient matrix for all positions
            LOGGER.finest("Creating gradient matrix for all positions.");
            Matrix fullGradientMatrix = new Matrix(maskedInput.length, hiddenSize);
            
            // Set gradient only for masked position
             LOGGER.finest("Setting gradient for masked position: " + maskedPosition);
            for (int j = 0; j < hiddenSize; j++) {
                fullGradientMatrix.set(maskedPosition, j, layerGradient.get(0, j));
            }
            
            // Calculate gradient
            LOGGER.finest("Calculating gradient for layer: " + (layerIndex + 1));
            double[][] gradient = layer.backpropagate(fullGradientMatrix.getData(), previousLayerOutput.getData());
            previousLayerOutput = new Matrix(gradient);
            LOGGER.finest("Gradient calculated for layer: " + (layerIndex + 1));
        }
          LOGGER.fine("Backpropagation completed for masked position: " + maskedPosition);
    }

    private void updateOutputLayer(Matrix outputGradient, Matrix predictedToken) {
        LOGGER.fine("Updating output layer weights and biases.");
        // Calculate weight gradients
        LOGGER.finest("Calculating weight gradients.");
        Matrix weightGradient = predictedToken.transpose().multiply(outputGradient);
        LOGGER.finest("Weight gradients calculated.");
        
        // Update weights and biases
         LOGGER.finest("Updating weights.");
        for (int i = 0; i < hiddenSize; i++) {
            for (int j = 0; j < vocabSize; j++) {
                outputWeights.getData()[i][j] -= optimizer.getLearningRate() * weightGradient.get(i, j);
            }
        }
        LOGGER.finest("Weights updated.");
        
        LOGGER.finest("Updating biases.");
        for (int j = 0; j < vocabSize; j++) {
            outputBiases.getData()[0][j] -= optimizer.getLearningRate() * outputGradient.get(0, j);
        }
         LOGGER.finest("Biases updated.");
          LOGGER.fine("Output layer weights and biases updated.");
    }

    private double computeLoss(double[] predictedLogits, double[] labelVector) {
        LOGGER.finest("Computing loss.");
        double loss = 0;
        for (int i = 0; i < predictedLogits.length; i++) {
            loss += labelVector[i] * Math.log(predictedLogits[i] + 1e-10); // Cross-entropy
        }
         LOGGER.finest("Loss computed: " + loss);
        return -loss;
    }

    private double[] computeGradient(double[] predictedLogits, double[] labelVector) {
         LOGGER.finest("Computing gradient.");
        double[] gradient = new double[predictedLogits.length];
        for (int i = 0; i < predictedLogits.length; i++) {
            gradient[i] = predictedLogits[i] - labelVector[i];
        }
         LOGGER.finest("Gradient computed.");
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
