package io.nirahtech.artificialintelligence.neuronalnetwork.transformers.bert;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

import io.nirahtech.artificialintelligence.neuronalnetwork.transformers.gpt.SelfAttention;
import io.nirahtech.artificialintelligence.utils.MatrixUtils;

public final class MultiHeadAttention {
    private final List<SelfAttention> heads;
    private final int numHeads;
    private final int headDim;
    private final double[][] Wq;
    private final double[][] Wk;
    private final double[][] Wv;
    private final double[][] Wo;
     private double learningRate = 0.001;

    // Variables pour stocker les sorties intermédiaires nécessaires à la rétropropagation
    private double[][] lastInput;
    private double[][] lastQ;
    private double[][] lastK;
    private double[][] lastV;
    private double[][] lastAttentionOutput;

    public MultiHeadAttention(int inputDim, int hiddenSize, int numHeads) {
        this.numHeads = numHeads;
        this.headDim = hiddenSize / numHeads;

        // Initialisation des têtes d'attention
        this.heads = new ArrayList<>();
        for (int i = 0; i < numHeads; i++) {
            heads.add(new SelfAttention(inputDim, headDim));
        }

        // Initialisation des matrices de projection (poids aléatoires)
        Random rand = new Random();
        this.Wq = randomMatrix(inputDim, hiddenSize, rand);
        this.Wk = randomMatrix(inputDim, hiddenSize, rand);
        this.Wv = randomMatrix(inputDim, hiddenSize, rand);
        this.Wo = randomMatrix(hiddenSize, inputDim, rand);
    }

    public double[][] attention(double[][] Q, double[][] K, double[][] V) {
        int seqLength = Q.length;
        double[][] output = new double[seqLength][numHeads * headDim];
        
        double[][] allHeadsOutput = new double[seqLength][numHeads*headDim];

        for (int h = 0; h < numHeads; h++) {
            // Extraire les parties dédiées à cette tête
            double[][] Qh = MatrixUtils.extractHead(Q, h, headDim);
            double[][] Kh = MatrixUtils.extractHead(K, h, headDim);
            double[][] Vh = MatrixUtils.extractHead(V, h, headDim);

            // Appliquer la self-attention avec la tête correspondante
            double[][] attentionOutput = heads.get(h).attention(Qh, Kh, Vh);

            // Stocker la sortie
            for (int i = 0; i < seqLength; i++) {
                System.arraycopy(attentionOutput[i], 0, output[i], h * headDim, headDim);
            }
        }
        this.lastAttentionOutput = output;

        return output;
    }
    
    public double[][] applyMultiHeadAttention(double[][] input) {
        this.lastInput = input;
        // Projeter l'entrée en Q, K, V
        this.lastQ = MatrixUtils.matrixMultiply(input, Wq);
        this.lastK = MatrixUtils.matrixMultiply(input, Wk);
        this.lastV = MatrixUtils.matrixMultiply(input, Wv);

        // Appliquer l'attention multi-tête
        double[][] attentionOutput = attention(lastQ, lastK, lastV);

        // Re-projeter via Wo
        double[][] finalOutput = MatrixUtils.matrixMultiply(attentionOutput, Wo);

        return finalOutput;
    }

    private double[][] randomMatrix(int rows, int cols, Random rand) {
        double[][] matrix = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = rand.nextGaussian() * 0.01;
            }
        }
        return matrix;
    }

    public void backpropagate(double[][] dLastAttentionOutput, double[][] dQ, double[][] dK, double[][] dV) {
         // Calculer le gradient de Wo
        double[][] dWo = MatrixUtils.matrixMultiply(MatrixUtils.transpose(lastAttentionOutput), dLastAttentionOutput);

         // Calcul du gradient pour les têtes d'attention
        double[][] dHeads = MatrixUtils.matrixMultiply(dLastAttentionOutput, MatrixUtils.transpose(Wo));

        int seqLength = dLastAttentionOutput.length;

        
        for(int h = 0; h < numHeads; h++){
            double[][] dQh = MatrixUtils.extractHead(dQ, h, headDim);
            double[][] dKh = MatrixUtils.extractHead(dK, h, headDim);
            double[][] dVh = MatrixUtils.extractHead(dV, h, headDim);

           heads.get(h).backpropagate(MatrixUtils.extractHead(dHeads,h,headDim),dQh,dKh,dVh);
        }
       
       // Calcul des gradients pour Wq, Wk et Wv
        double[][] dWq = MatrixUtils.matrixMultiply(MatrixUtils.transpose(lastInput), lastQ);
        double[][] dWk = MatrixUtils.matrixMultiply(MatrixUtils.transpose(lastInput), lastK);
        double[][] dWv = MatrixUtils.matrixMultiply(MatrixUtils.transpose(lastInput), lastV);
          
         // Update des poids
          updateWeights(Wo,dWo);
          updateWeights(Wq,dWq);
          updateWeights(Wk,dWk);
          updateWeights(Wv,dWv);
        
    }
    
        private void updateWeights(double[][] weights, double[][] gradients) {
        for (int i = 0; i < weights.length; i++) {
            for (int j = 0; j < weights[0].length; j++) {
                weights[i][j] -= learningRate * gradients[i][j];
            }
        }
    }

    public double[] applyMultiHeadAttention(double[] input) {
         // Projeter l'entrée en Q, K, V
        double[][] matrix = MatrixUtils.createMatrix(input);
        this.lastInput = matrix;
        this.lastQ = MatrixUtils.matrixMultiply(matrix, Wq);
        this.lastK = MatrixUtils.matrixMultiply(matrix, Wk);
        this.lastV = MatrixUtils.matrixMultiply(matrix, Wv);

        // Appliquer l'attention multi-tête
        double[][] attentionOutput = attention(lastQ, lastK, lastV);

        // Re-projeter via Wo
        double[][] finalOutput = MatrixUtils.matrixMultiply(attentionOutput, Wo);
        
        return MatrixUtils.createArray(finalOutput);
    }
}
