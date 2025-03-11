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
import io.nirahtech.artificialintelligence.utils.Log;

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
        Log.info("Initializing BidirectionalEncoderRepresentationsTransformer (BERT) with:");
        Log.info("  - numAttentionHeads: " + numAttentionHeads);
        Log.info("  - hiddenSize: " + hiddenSize);
        Log.info("  - numLayers: " + numLayers);
        Log.info("  - learningRate: " + learningRate);
        Log.info("  - beta1: " + beta1);
        Log.info("  - beta2: " + beta2);
        Log.info("  - epsilon: " + epsilon);

        this.tokenizer = Tokenizer.getInstance();
        this.layers = new ArrayList<>();
        this.hiddenSize = hiddenSize;
        this.numLayers = numLayers;
        this.optimizer = new AdamOptimizer(learningRate, beta1, beta2, epsilon);
        this.random = new Random();
        this.vocabSize = tokenizer.getVocabSize();
        
        Log.debug("BERT Constructor - Start");
        // Initialize Transformer layers
        for (int i = 0; i < this.numLayers; i++) {
            Log.trace("Adding layer: " + (i + 1) + " / " + this.numLayers);
            layers.add(new TransformerLayer(numAttentionHeads, hiddenSize));
        }
        Log.trace("All layers added.");

        // Initialize output layer parameters
        this.outputWeights = Matrix.random(hiddenSize, vocabSize);
        this.outputBiases = new Matrix(1, vocabSize);
        Log.debug("BERT Constructor - End");
        Log.info("BidirectionalEncoderRepresentationsTransformer (BERT) initialized.");
    }

    @Override
    public double[] encode(double[] input) {
        Log.debug("Encoding input sequence.");
        // Convert input to token matrix
        int[] tokens = Arrays.stream(input).mapToInt(d -> (int) d).toArray();
        Log.trace("Input sequence tokenized. Number of tokens: " + tokens.length);
        Matrix tokenMatrix = createTokenMatrix(tokens);
        Log.trace("Token matrix created with dimensions: [" + tokenMatrix.getRows() + "x" + tokenMatrix.getCols() + "]");

        // Apply Transformer layers
        Matrix output = tokenMatrix;
        Log.trace("Applying Transformer layers.");
        for (int i = 0; i < layers.size(); i++) {
            Log.trace("Applying layer: "+ (i+1) + "/" + layers.size());
            TransformerLayer layer = layers.get(i);
            double[][] data = layer.apply(output.getData());
            output = new Matrix(data);
             Log.trace("Layer " + (i+1) + " applied.");
        }
        Log.trace("All Transformer layers applied. Encoding completed.");
        
        return output.toVector();
    }

    private Matrix createTokenMatrix(int[] tokens) {
        Log.debug("Creating token matrix with size: [" + tokens.length + "x" + hiddenSize + "].");
        double[][] tokenMatrixData = new double[tokens.length][hiddenSize];
        for (int i = 0; i < tokens.length; i++) {
            for (int j = 0; j < hiddenSize; j++) {
                tokenMatrixData[i][j] = random.nextGaussian() * 0.01; // Random values for example
            }
        }
        Log.debug("Token matrix created.");
        return Matrix.fromArray(tokenMatrixData);
    }

    @Override
    public double[] decode(double[] input) {
        Log.debug("Decoding input sequence.");
        // Apply output layer to get probabilities over vocabulary
        Matrix inputMatrix = Matrix.fromVector(input, 1, input.length);
        Log.trace("Input matrix created with dimensions: [" + inputMatrix.getRows() + "x" + inputMatrix.getCols() + "]");
        
        Matrix logits = inputMatrix.multiply(outputWeights).add(outputBiases);
        Log.trace("Logits calculated.");
        
        double[] result = softmax(logits.toVector());
        Log.debug("Decoding completed.");
        return result;
    }

    private double[] softmax(double[] scores) {
        Log.trace("Applying softmax.");
        double[] output = new double[scores.length];
        double max = Arrays.stream(scores).max().orElse(0);
        double sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum += Math.exp(scores[i] - max);
        }
        for (int i = 0; i < scores.length; i++) {
            output[i] = Math.exp(scores[i] - max) / sum;
        }
        Log.trace("Softmax applied.");
        return output;
    }

    @Override
    public void train(double[][] batchInput, double[][] batchLabels) {
        Log.info("Starting training with a batch of size: " + batchInput.length);
        // Convert inputs to list of token sequences
        List<int[]> inputSequences = new ArrayList<>();
        for (double[] input : batchInput) {
            inputSequences.add(Arrays.stream(input).mapToInt(d -> (int) d).toArray());
        }
        Log.trace("Batch input converted to token sequences. Number of sequences: " + inputSequences.size());
        
        List<int[]> labelsSequences = new ArrayList<>();
        for (double[] label : batchLabels) {
            labelsSequences.add(Arrays.stream(label).mapToInt(d -> (int) d).toArray());
        }
         Log.trace("Batch labels converted to token sequences. Number of sequences: " + labelsSequences.size());

        // Iterate over each sequence in the batch
        for (int i = 0; i < inputSequences.size(); i++) {
             Log.debug("Processing sequence: " + (i+1) + "/" + inputSequences.size());
            int[] inputSequence = inputSequences.get(i);
            int[] labelsSequence = labelsSequences.get(i);

            // Apply masking
            Log.trace("Applying masking to input sequence.");
            MaskedToken maskedToken = Masking.maskTokens(inputSequence, tokenizer);
            int[] maskedInput = maskedToken.maskedTokens;
            List<Integer> maskedLabels = maskedToken.labels;
            List<Integer> maskedPositions = maskedToken.positions;
            Log.trace("Masking applied. Number of masked tokens: " + maskedLabels.size());
            
            // Encode the masked sequence
             Log.trace("Encoding the masked sequence.");
            double[] encoded = encode(Arrays.stream(maskedInput).asDoubleStream().toArray());
            Matrix encodedMatrix = Matrix.fromVector(encoded, maskedInput.length, hiddenSize);
            Log.trace("Masked sequence encoded. Encoding matrix created with dimensions: [" + encodedMatrix.getRows() + "x" + encodedMatrix.getCols() + "]");

            // For each masked token, predict the original token
            Log.debug("Predicting masked tokens.");
            for (int j = 0; j < maskedLabels.size(); j++) {
                 Log.trace("Predicting masked token: " + (j+1) + "/" + maskedLabels.size());
                int maskedLabel = maskedLabels.get(j);
                int maskedPosition = maskedPositions.get(j);

                // Extract the masked token representation from encoding
                Log.trace("Extracting token representation for masked token at position: " + maskedPosition);
                double[] tokenVector = new double[hiddenSize];
                for (int k = 0; k < hiddenSize; k++) {
                    tokenVector[k] = encodedMatrix.get(maskedPosition, k);
                }
                Matrix tokenMatrix = Matrix.fromVector(tokenVector, 1, hiddenSize);
                Log.trace("Token vector extracted. Dimensions: [" + tokenMatrix.getRows() + "x" + tokenMatrix.getCols() + "]");
                // Prediction and loss calculation
                 Log.trace("Decoding token vector to predict label.");
                double[] predictedLogits = decode(tokenVector);
                double[] labelVector = new double[vocabSize];
                labelVector[maskedLabel] = 1.0; // One-hot encoding for correct token
                Matrix labelMatrix = Matrix.fromVector(labelVector, 1, vocabSize);
                Log.trace("Prediction completed.");
                
                double loss = computeLoss(predictedLogits, labelVector);

                // Calculate gradients
                Log.trace("Calculating gradients.");
                double[] outputGradient = computeGradient(predictedLogits, labelVector);
                Matrix outputGradientMatrix = Matrix.fromVector(outputGradient, 1, vocabSize);
                Log.trace("Gradients calculated.");

                // Update output layer weights and biases
                Log.trace("Updating output layer.");
                updateOutputLayer(outputGradientMatrix, tokenMatrix);
                Log.trace("Output layer updated.");

                // Backpropagation through Transformer layers
                Log.trace("Starting backpropagation through Transformer layers.");
                backpropagate(outputGradientMatrix, tokenMatrix, maskedInput, maskedPosition);
                Log.trace("Backpropagation completed.");

                 Log.info("Loss: " + loss + " for masked token: " + maskedLabel + " at position: " + maskedPosition);
            }
             Log.debug("Finished to process sequence: " + (i+1) + "/" + inputSequences.size());
        }
          Log.info("Training completed.");
    }
    
    private void backpropagate(Matrix outputGradient, Matrix predictedToken, int[] maskedInput, int maskedPosition) {
        Log.debug("Starting backpropagation for masked position: " + maskedPosition);
        // Create an input for the first layer
        Log.trace("Creating input for the first layer.");
        Matrix previousLayerOutput = createTokenMatrix(maskedInput);
        Log.trace("Input for the first layer created. Dimensions: [" + previousLayerOutput.getRows() + "x" + previousLayerOutput.getCols() + "]");
        
        // Backpropagate through Transformer layers
        Matrix layerGradient = outputGradient;
         Log.trace("Starting backpropagation through Transformer layers.");
        for (int layerIndex = numLayers - 1; layerIndex >= 0; layerIndex--) {
             Log.trace("Backpropagating through layer: " + (layerIndex + 1) + "/" + numLayers);
            TransformerLayer layer = layers.get(layerIndex);
            
            // Create gradient matrix for all positions
            Log.trace("Creating gradient matrix for all positions.");
            Matrix fullGradientMatrix = new Matrix(maskedInput.length, hiddenSize);
            
            // Set gradient only for masked position
             Log.trace("Setting gradient for masked position: " + maskedPosition);
            for (int j = 0; j < hiddenSize; j++) {
                fullGradientMatrix.set(maskedPosition, j, layerGradient.get(0, j));
            }
            
            // Calculate gradient
            Log.trace("Calculating gradient for layer: " + (layerIndex + 1));
            double[][] gradient = layer.backpropagate(fullGradientMatrix.getData(), previousLayerOutput.getData());
            previousLayerOutput = new Matrix(gradient);
            Log.trace("Gradient calculated for layer: " + (layerIndex + 1));
        }
          Log.debug("Backpropagation completed for masked position: " + maskedPosition);
    }

    private void updateOutputLayer(Matrix outputGradient, Matrix predictedToken) {
        Log.debug("Updating output layer weights and biases.");
        // Calculate weight gradients
        Log.trace("Calculating weight gradients.");
        Matrix weightGradient = predictedToken.transpose().multiply(outputGradient);
        Log.trace("Weight gradients calculated.");
        
        // Update weights and biases
         Log.trace("Updating weights.");
        for (int i = 0; i < hiddenSize; i++) {
            for (int j = 0; j < vocabSize; j++) {
                outputWeights.getData()[i][j] -= optimizer.getLearningRate() * weightGradient.get(i, j);
            }
        }
        Log.trace("Weights updated.");
        
        Log.trace("Updating biases.");
        for (int j = 0; j < vocabSize; j++) {
            outputBiases.getData()[0][j] -= optimizer.getLearningRate() * outputGradient.get(0, j);
        }
         Log.trace("Biases updated.");
          Log.debug("Output layer weights and biases updated.");
    }

    private double computeLoss(double[] predictedLogits, double[] labelVector) {
        Log.trace("Computing loss.");
        double loss = 0;
        for (int i = 0; i < predictedLogits.length; i++) {
            loss += labelVector[i] * Math.log(predictedLogits[i] + 1e-10); // Cross-entropy
        }
         Log.trace("Loss computed: " + loss);
        return -loss;
    }

    private double[] computeGradient(double[] predictedLogits, double[] labelVector) {
         Log.trace("Computing gradient.");
        double[] gradient = new double[predictedLogits.length];
        for (int i = 0; i < predictedLogits.length; i++) {
            gradient[i] = predictedLogits[i] - labelVector[i];
        }
         Log.trace("Gradient computed.");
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
