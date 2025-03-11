# Artificial Intelligence Library: BERT and Neural Networks

This library provides implementations of various artificial intelligence algorithms, including a simplified Bidirectional Encoder Representations from Transformers (BERT) model, feed-forward neural networks, and utility classes for tasks like tokenization, masking, and optimization.

## Table of Contents

-   [Overview](#overview)
-   [Key Components](#key-components)
    -   [Bidirectional Encoder Representations from Transformers (BERT)](#bidirectional-encoder-representations-from-transformers-bert)
    -   [Feed-Forward Neural Network](#feed-forward-neural-network)
    -   [Multi-Head Attention](#multi-head-attention)
    -   [Self-Attention](#self-attention)
    -   [Transformer Layer](#transformer-layer)
    -   [Tokenizer](#tokenizer)
    -   [Masking](#masking)
    -   [Optimizers](#optimizers)
    -   [Matrix Utilities](#matrix-utilities)
-   [Usage Examples](#usage-examples)
    -   [Training a BERT Model](#training-a-bert-model)
    -   [Using the BERT Model](#using-the-bert-model)
    -   [Training a Feed-Forward Neural Network](#training-a-feed-forward-neural-network)
-   [Running the Code](#running-the-code)
-   [Future Improvements](#future-improvements)
-   [Contributing](#contributing)
-   [License](#license)

## Overview

This project is a Java-based library designed to explore and implement core concepts of artificial intelligence, with a focus on neural networks and Transformer models like BERT. The library is designed to be educational and extensible, allowing you to experiment with different architectures and algorithms.

## Key Components

### Bidirectional Encoder Representations from Transformers (BERT)

The `BidirectionalEncoderRepresentationsTransformer` class implements a simplified version of the BERT model. It utilizes multiple `TransformerLayer` instances to process input sequences bidirectionally, a `Tokenizer` for handling vocabulary, and `Masking` for the masked language model pre-training task.

-   **Class:** `io.nirahtech.artificialintelligence.neuronalnetwork.transformers.bert.BidirectionalEncoderRepresentationsTransformer`
-   **Functionalities:**
    -   `encode(double[] input)`: Encodes an input sequence.
    -   `decode(double[] input)`: Decodes an encoded sequence to a probability distribution over the vocabulary.
    -   `train(double[][] batchInput, double[][] batchLabels)`: Trains the BERT model with batch input and labels.

### Feed-Forward Neural Network

The `FeedForwardMultiLayerPerceptronNeuronalNetwork` class implements a flexible feed-forward neural network with support for multiple hidden layers and customizable activation functions.

-   **Class:** `io.nirahtech.artificialintelligence.neuronalnetwork.mlp.FeedForwardMultiLayerPerceptronNeuronalNetwork`
-   **Functionalities:**
    -   `evaluate(double[] input)`: Evaluates an input with the neural network.
    -   `train(double[][] inputs, double[][] expectedOutputs, int epochs, double erreurCible)`: Trains the neural network with provided inputs and outputs.
    - `backPropagate(double[] outputErrors)`: Method to use backpropagation to train the model.

### Multi-Head Attention

The `MultiHeadAttention` class implements the multi-head attention mechanism used in Transformers.

-   **Class:** `io.nirahtech.artificialintelligence.neuronalnetwork.transformers.bert.MultiHeadAttention`
-   **Functionalities:**
    -   `attention(double[][] Q, double[][] K, double[][] V)`: Computes the attention between the Query, Key, and Value matrices.
    -   `applyMultiHeadAttention(double[][] input)`: Applies multi-head attention to an input matrix.
     -    `applyMultiHeadAttention(double[] input)`: Applies multi-head attention to an input vector.
    -   `backpropagate(double[][] dLastAttentionOutput, double[][] dQ, double[][] dK, double[][] dV)`: Performs backpropagation through the multi-head attention mechanism.

### Self-Attention

The `SelfAttention` class implements the self-attention mechanism.

-   **Class:** `io.nirahtech.artificialintelligence.neuronalnetwork.transformers.gpt.SelfAttention`
-   **Functionalities:**
    -   `attention(double[][] Q, double[][] K, double[][] V)`: Computes the self-attention between the Query, Key, and Value matrices.
    -   `backpropagate(double[][] head, double[][] dQh, double[][] dKh, double[][] dVh)`: Performs backpropagation through the self-attention mechanism.

### Transformer Layer

The `TransformerLayer` class implements a single layer of the Transformer network, combining multi-head attention and a feed-forward neural network with residual connections and layer normalization.

-   **Class:** `io.nirahtech.artificialintelligence.neuronalnetwork.transformers.TransformerLayer`
-   **Functionalities:**
    -   `apply(double[][] input)`: Applies the Transformer layer to an input matrix.
    -   `backpropagate(double[][] layerGradientMatrix, double[][] previousLayerOutput)`: Performs backpropagation through the Transformer layer.

### Tokenizer

The `Tokenizer` class provides basic tokenization capabilities, including handling of unknown tokens and a simple vocabulary.

-   **Class:** `io.nirahtech.artificialintelligence.neuronalnetwork.transformers.Tokenizer`
-   **Functionalities:**
    -   `tokenize(String sentence)`: Tokenizes a sentence into an array of token IDs.
    -   `detokenize(int[] tokenIds)`: Converts an array of token IDs back to a sentence.
    -   `getTokenById(int id)`: Retrieves the token string corresponding to a given ID.
    -   `getVocabSize()`: Returns the size of the vocabulary.

### Masking

The `Masking` class handles the masking of tokens for the Masked Language Modeling task.

-   **Class:** `io.nirahtech.artificialintelligence.neuronalnetwork.transformers.bert.Masking`
-   **Functionalities:**
    -   `maskTokens(int[] input, Tokenizer tokenizer)`: Masks tokens in an input sequence.

### Optimizers

The `AdamOptimizer` class implements the Adam optimization algorithm, used for weight updates.

-   **Class:** `io.nirahtech.artificialintelligence.neuronalnetwork.transformers.optimizers.AdamOptimizer`
-   **Functionalities:**
    -   `updateWeights(double[] weights, double[] gradients)`: Updates the weights based on the computed gradients.

### Matrix Utilities

The `MatrixUtils` class provides utility functions for matrix operations.

-   **Class:** `io.nirahtech.artificialintelligence.utils.MatrixUtils`
-   **Functionalities:**
    -   `matrixMultiply(double[][] A, double[][] B)`: Performs matrix multiplication.
    -   `transpose(double[][] matrix)`: Transposes a matrix.
    -   `extractHead(double[][] matrix, int head, int headDim)`: Extracts a specific head from a multi-head matrix.
    -   `createMatrix(double[] input)`: Creates a matrix from a vector.
    -   `createArray(double[][] matrix)`: Creates an array from a matrix.
    -  `matrixToVector(double[][] matrix)`: convert a matrix to a vector.
    -  `vectorToMatrix(double[] vector, int rows, int cols)`: convert a vector to a matrix.

## Usage Examples

### Training a BERT Model

Here's an example of how to create and train a BERT model:

```java
import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.bert.BidirectionalEncoderRepresentationsTransformer;

public class Main {
    public static void main(String[] args) {
        // Create a BERT model
        int numAttentionHeads = 2;
        int hiddenSize = 64;
        int numLayers = 2;
        double learningRate = 0.001;
        double beta1 = 0.9;
        double beta2 = 0.999;
        double epsilon = 1e-8;

        BidirectionalEncoderRepresentationsTransformer bertModel = new BidirectionalEncoderRepresentationsTransformer(
                numAttentionHeads, hiddenSize, numLayers, learningRate, beta1, beta2, epsilon
        );

        // Training data (replace with your actual data)
        double[][] batchInput = {
                {5, 6, 12, 13, 14}, // "hello world is on mat"
                {9, 10, 12, 13, 14}, // "the cat is on mat"
                {9, 11, 12, 13, 14} // "the dog is on mat"
        };

        double[][] batchLabels = {
                {5, 6, 12, 13, 14}, // "hello world is on mat"
                {9, 10, 12, 13, 14}, // "the cat is on mat"
                {9, 11, 12, 13, 14} // "the dog is on mat"
        };

        // Train the model
        bertModel.train(batchInput, batchLabels);
    }
}
