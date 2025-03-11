package io.nirahtech.artificialintelligence.neuronalnetwork.transformers.gpt;

import java.util.Random;

public final class SelfAttention {
    private final double[][] queryWeights;
    private final double[][] keyWeights;
    private final double[][] valueWeights;

    // Variables pour stocker les sorties intermédiaires nécessaires à la rétropropagation
    private double[][] lastQ;
    private double[][] lastK;
    private double[][] lastV;
    private double[][] lastAttentionWeights;
    
    private double learningRate = 0.001;

    public SelfAttention(int inputDim, int outputDim) {
        Random rand = new Random();
        this.queryWeights = new double[inputDim][outputDim];
        this.keyWeights = new double[inputDim][outputDim];
        this.valueWeights = new double[inputDim][outputDim];

        initializeWeights(queryWeights, rand);
        initializeWeights(keyWeights, rand);
        initializeWeights(valueWeights, rand);
    }

    private void initializeWeights(double[][] weights, Random rand) {
        for (int i = 0; i < weights.length; i++) {
            for (int j = 0; j < weights[0].length; j++) {
                weights[i][j] = rand.nextGaussian() * 0.01;
            }
        }
    }

    public double[][] attention(double[][] Q, double[][] K, double[][] V) {
        int seqLength = Q.length;

        // Calcul du produit scalaire Q * K^T
        double[][] scores = new double[seqLength][seqLength];
        for (int i = 0; i < seqLength; i++) {
            for (int j = 0; j < seqLength; j++) {
                scores[i][j] = dotProduct(Q[i], K[j]);
            }
        }

        // Appliquer Softmax aux scores d'attention
        double[][] attentionWeights = softmax(scores);

        // Calculer la sortie en appliquant les poids d'attention à V
        double[][] output = applyAttentionWeights(attentionWeights, V);
        
        // Stocker les valeurs intermédiaires pour la rétropropagation
        this.lastQ = Q;
        this.lastK = K;
        this.lastV = V;
        this.lastAttentionWeights = attentionWeights;
        return output;
    }

    private double dotProduct(double[] a, double[] b) {
        double result = 0;
        for (int i = 0; i < a.length; i++) {
            result += a[i] * b[i];
        }
        return result;
    }

    private double[][] softmax(double[][] scores) {
        int seqLen = scores.length;
        double[][] output = new double[seqLen][seqLen];

        for (int i = 0; i < seqLen; i++) {
            double max = Double.NEGATIVE_INFINITY;
            for (double score : scores[i]) {
                if (score > max) {
                    max = score;
                }
            }
            double sum = 0;
            for (int j = 0; j < seqLen; j++) {
                sum += Math.exp(scores[i][j] - max);
            }
            for (int j = 0; j < seqLen; j++) {
                output[i][j] = Math.exp(scores[i][j] - max) / sum;
            }
        }
        return output;
    }

    private double[][] applyAttentionWeights(double[][] attentionWeights, double[][] V) {
        int seqLength = attentionWeights.length;
        int featureDim = V[0].length;
        double[][] output = new double[seqLength][featureDim];

        for (int i = 0; i < seqLength; i++) {
            for (int j = 0; j < featureDim; j++) {
                for (int k = 0; k < seqLength; k++) {
                    output[i][j] += attentionWeights[i][k] * V[k][j];
                }
            }
        }
        return output;
    }

    public void backpropagate(double[][] dHead, double[][] dQh, double[][] dKh, double[][] dVh) {
         int seqLength = dHead.length;
         int headDim = dHead[0].length;

          // Gradient de V
        for (int i = 0; i < seqLength; i++) {
            for (int j = 0; j < headDim; j++) {
                for (int k = 0; k < seqLength; k++) {
                   dVh[k][j] += lastAttentionWeights[i][k] * dHead[i][j];
                }
            }
        }

        // Gradient de Attention weights
         double[][] dAttentionWeights = new double[seqLength][seqLength];
        for (int i = 0; i < seqLength; i++) {
            for (int j = 0; j < seqLength; j++) {
                for (int k = 0; k < headDim; k++) {
                    dAttentionWeights[i][j] += lastV[j][k] * dHead[i][k];
                }
            }
        }

         // Gradient des scores
        double[][] dScores = new double[seqLength][seqLength];
        for (int i = 0; i < seqLength; i++) {
            for (int j = 0; j < seqLength; j++) {
                dScores[i][j] = 0;
                for (int k = 0; k < seqLength; k++) {
                    dScores[i][j] += dAttentionWeights[i][k] * (j == k ? (lastAttentionWeights[i][k] * (1 - lastAttentionWeights[i][k])) : (-lastAttentionWeights[i][k] * lastAttentionWeights[i][j]));
                }
            }
        }

        // Gradient de Q et K
         for (int i = 0; i < seqLength; i++) {
            for (int j = 0; j < headDim; j++) {
                for (int k = 0; k < seqLength; k++) {
                    dQh[i][j] += dScores[i][k] * lastK[k][j];
                    dKh[k][j] += dScores[i][k] * lastQ[i][j];
                }
            }
        }
        
        // Update des weight
          updateWeights(queryWeights,dQh);
          updateWeights(keyWeights,dKh);
          updateWeights(valueWeights,dVh);
    }

     private void updateWeights(double[][] weights, double[][] gradients) {
        for (int i = 0; i < weights.length; i++) {
            for (int j = 0; j < weights[0].length; j++) {
                weights[i][j] -= learningRate * gradients[i][j];
            }
        }
    }
}
