package io.nirahtech.artificialintelligence.neuronalnetwork.transformers;

import java.util.Random;

public class Tensor {
    private final int depth, rows, cols;
    private final double[][][] data;

    // Constructeur principal
    public Tensor(int depth, int rows, int cols) {
        this.depth = depth;
        this.rows = rows;
        this.cols = cols;
        this.data = new double[depth][rows][cols];
    }

    // Initialisation aléatoire
    public static Tensor random(int depth, int rows, int cols) {
        Tensor tensor = new Tensor(depth, rows, cols);
        Random rand = new Random();
        double stddev = 1.0 / Math.sqrt(cols);
        for (int d = 0; d < depth; d++) {
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    tensor.data[d][i][j] = rand.nextGaussian() * stddev;
                }
            }
        }
        return tensor;
    }

    // Accès aux données
    public double get(int d, int i, int j) {
        return this.data[d][i][j];
    }

    public void set(int d, int i, int j, double value) {
        this.data[d][i][j] = value;
    }

    // Extraction d'une matrice spécifique
    public Matrix getMatrix(int d) {
        Matrix matrix = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++) {
            System.arraycopy(this.data[d][i], 0, matrix.getData()[i], 0, cols);
        }
        return matrix;
    }

    // Affichage pour debug
    public void print() {
        for (int d = 0; d < depth; d++) {
            System.out.println("Tensor depth: " + d);
            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    System.out.printf("%.3f ", data[d][i][j]);
                }
                System.out.println();
            }
            System.out.println();
        }
    }
}
