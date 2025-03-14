package io.nirahtech.fragments.artificialintelligence.utils;


public final class MatrixUtils {
    private MatrixUtils() {
        // Private constructor to prevent instantiation
    }

    public static double[][] matrixMultiply(double[][] A, double[][] B) {
        int rows = A.length;
        int cols = B[0].length;
        int common = A[0].length;
        double[][] result = new double[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                for (int k = 0; k < common; k++) {
                    result[i][j] += A[i][k] * B[k][j];
                }
            }
        }
        return result;
    }

    public static double[][] transpose(double[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        double[][] transposed = new double[cols][rows];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transposed[j][i] = matrix[i][j];
            }
        }
        return transposed;
    }

    public static double[][] extractHead(double[][] matrix, int head, int headDim) {
        double[][] headMatrix = new double[matrix.length][headDim];
        for (int i = 0; i < matrix.length; i++) {
            System.arraycopy(matrix[i], head * headDim, headMatrix[i], 0, headDim);
        }
        return headMatrix;
    }

    public static double[][] createMatrix(double[] input) {
        double[][] matrix = new double[1][input.length];
        System.arraycopy(input, 0, matrix[0], 0, input.length);
        return matrix;
    }

    public static double[] createArray(double[][] matrix) {
        return matrix[0];
    }
    
    public static double[][] scaleMatrix(double[][] matrix, double scale) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] /= scale;
            }
        }
        return matrix;
    }

     public static double[] matrixToVector(double[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        double[] vector = new double[rows * cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                vector[i * cols + j] = matrix[i][j];
            }
        }

        return vector;
    }
    
        public static double[][] vectorToMatrix(double[] vector, int rows, int cols) {
        double[][] matrix = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = vector[i * cols + j];
            }
        }
        return matrix;
    }

    public static double[] matrixMultiply(double[] input, double[][] matrix) {
        double[] result = new double[matrix.length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < input.length; j++) {
                result[i] += input[j] * matrix[i][j];
            }
        }
        return result;
    }

}
