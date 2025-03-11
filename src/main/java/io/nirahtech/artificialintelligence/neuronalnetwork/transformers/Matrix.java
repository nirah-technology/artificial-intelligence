package io.nirahtech.artificialintelligence.neuronalnetwork.transformers;

import java.util.Random;

public class Matrix {
    private final int rows, cols;
    private final double[][] data;

    // Primary constructor
    public Matrix(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.data = new double[rows][cols];
    }
    
    // Constructor with initial data
    public Matrix(double[][] data) {
        this.rows = data.length;
        this.cols = data[0].length;
        this.data = new double[rows][cols];
        
        for (int i = 0; i < rows; i++) {
            System.arraycopy(data[i], 0, this.data[i], 0, cols);
        }
    }

    // Initialize with random values using Xavier Glorot initialization
    public static Matrix random(int rows, int cols) {
        Matrix mat = new Matrix(rows, cols);
        Random rand = new Random();
        double stddev = 1.0 / Math.sqrt(cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                mat.data[i][j] = rand.nextGaussian() * stddev;
            }
        }
        return mat;
    }

    // Matrix addition
    public Matrix add(Matrix other) {
        if (this.rows != other.rows || this.cols != other.cols) {
            throw new IllegalArgumentException("Dimensions do not match for addition!");
        }
        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result.data[i][j] = this.data[i][j] + other.data[i][j];
            }
        }
        return result;
    }

    // Matrix subtraction
    public Matrix subtract(Matrix other) {
        if (this.rows != other.rows || this.cols != other.cols) {
            throw new IllegalArgumentException("Dimensions do not match for subtraction!");
        }
        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result.data[i][j] = this.data[i][j] - other.data[i][j];
            }
        }
        return result;
    }

    // Element-wise multiplication (Hadamard product)
    public Matrix elementWiseMultiply(Matrix other) {
        if (this.rows != other.rows || this.cols != other.cols) {
            throw new IllegalArgumentException("Dimensions do not match for element-wise multiplication!");
        }
        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result.data[i][j] = this.data[i][j] * other.data[i][j];
            }
        }
        return result;
    }

    // Matrix-vector multiplication
    public double[] multiply(double[] vector) {
        if (vector.length != this.cols) {
            throw new IllegalArgumentException("Incompatible size for matrix-vector multiplication!");
        }
        double[] result = new double[this.rows];
        for (int i = 0; i < this.rows; i++) {
            double sum = 0;
            for (int j = 0; j < this.cols; j++) {
                sum += this.data[i][j] * vector[j];
            }
            result[i] = sum;
        }
        return result;
    }

    // Matrix-matrix multiplication
    public Matrix multiply(Matrix other) {
        if (this.cols != other.rows) {
            throw new IllegalArgumentException("Incompatible size for matrix multiplication!");
        }
        Matrix result = new Matrix(this.rows, other.cols);
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < other.cols; j++) {
                double sum = 0;
                for (int k = 0; k < this.cols; k++) {
                    sum += this.data[i][k] * other.data[k][j];
                }
                result.data[i][j] = sum;
            }
        }
        return result;
    }

    // Scalar multiplication
    public Matrix multiply(double scalar) {
        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result.data[i][j] = this.data[i][j] * scalar;
            }
        }
        return result;
    }

    // Transpose
    public Matrix transpose() {
        Matrix transposed = new Matrix(cols, rows);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transposed.data[j][i] = this.data[i][j];
            }
        }
        return transposed;
    }

    // Apply function to each element
    public Matrix apply(Function function) {
        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result.data[i][j] = function.apply(this.data[i][j]);
            }
        }
        return result;
    }

    // Functional interface for element-wise operations
    public interface Function {
        double apply(double value);
    }

    // Get a specific element
    public double get(int row, int col) {
        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            throw new IndexOutOfBoundsException("Invalid indices: [" + row + "," + col + "]");
        }
        return data[row][col];
    }

    // Set a specific element
    public void set(int row, int col, double value) {
        if (row < 0 || row >= rows || col < 0 || col >= cols) {
            throw new IndexOutOfBoundsException("Invalid indices: [" + row + "," + col + "]");
        }
        data[row][col] = value;
    }

    // Convert to vector (row-major flattening)
    public double[] toVector() {
        double[] vector = new double[rows * cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                vector[i * cols + j] = data[i][j];
            }
        }
        return vector;
    }

    // Create a matrix from a flattened vector
    public static Matrix fromVector(double[] vector, int rows, int cols) {
        if (vector.length != rows * cols) {
            throw new IllegalArgumentException("Vector length does not match matrix dimensions");
        }
        Matrix result = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result.data[i][j] = vector[i * cols + j];
            }
        }
        return result;
    }

    // Convert a 2D array to a Matrix
    public static Matrix fromArray(double[][] array) {
        int rows = array.length;
        int cols = (rows > 0) ? array[0].length : 0;
        Matrix matrix = new Matrix(rows, cols);
        for (int i = 0; i < rows; i++) {
            System.arraycopy(array[i], 0, matrix.data[i], 0, cols);
        }
        return matrix;
    }

    // Access to dimensions
    public int getRows() {
        return rows;
    }

    public int getCols() {
        return cols;
    }

    // Get the data array
    public double[][] getData() {
        return this.data;
    }

    // Create identity matrix
    public static Matrix identity(int size) {
        Matrix identity = new Matrix(size, size);
        for (int i = 0; i < size; i++) {
            identity.data[i][i] = 1.0;
        }
        return identity;
    }

    // Debug print
    public void print() {
        for (double[] row : data) {
            for (double val : row) {
                System.out.printf("%.3f ", val);
            }
            System.out.println();
        }
    }

    // Element-wise indexing operator (helps with compatibility in BERT code)
    public double[] operator_get(int row) {
        if (row < 0 || row >= rows) {
            throw new IndexOutOfBoundsException("Invalid row index: " + row);
        }
        return data[row];
    }
}