package io.nirahtech.fragments.artificialintelligence.neuralnetwork;

import java.util.Arrays;

import io.nirahtech.fragments.artificialintelligence.neuralnetwork.functions.ActivationFunction;

public class Tensor {
    
    private final double[][] data;
    private final int rows;
    private final int cols;

    /**
     * Constructeur pour initialiser un Tensor avec des dimensions données.
     *
     * @param rows Nombre de lignes du Tensor.
     * @param cols Nombre de colonnes du Tensor.
     */
    public Tensor(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.data = new double[rows][cols];
    }

    /**
     * Constructeur pour initialiser un Tensor avec des données spécifiques.
     *
     * @param data Matrice de données à copier dans le Tensor.
     */
    public Tensor(double[][] data) {
        this.rows = data.length;
        this.cols = data[0].length;
        this.data = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            System.arraycopy(data[i], 0, this.data[i], 0, cols);
        }
    }

    /**
     * Récupère le nombre de lignes du Tensor.
     *
     * @return Le nombre de lignes.
     */
    public int getRows() {
        return rows;
    }

    /**
     * Récupère le nombre de colonnes du Tensor.
     *
     * @return Le nombre de colonnes.
     */
    public int getCols() {
        return cols;
    }

    /**
     * Récupère la valeur à la position spécifiée dans le Tensor.
     *
     * @param row Index de la ligne.
     * @param col Index de la colonne.
     * @return La valeur à la position (row, col).
     */
    public double get(int row, int col) {
        return data[row][col];
    }

    /**
     * Définit la valeur à la position spécifiée dans le Tensor.
     *
     * @param row Index de la ligne.
     * @param col Index de la colonne.
     * @param value La valeur à assigner.
     */
    public void set(int row, int col, double value) {
        data[row][col] = value;
    }

    /**
     * Effectue l'addition de deux tensors.
     *
     * @param other Le Tensor à additionner.
     * @return Un nouveau Tensor résultant de l'addition.
     */
    public Tensor add(Tensor other) {
        if (this.rows != other.rows || this.cols != other.cols) {
            throw new IllegalArgumentException("Dimensions must be the same for addition.");
        }
        Tensor result = new Tensor(this.rows, this.cols);
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                result.set(i, j, this.get(i, j) + other.get(i, j));
            }
        }
        return result;
    }

    /**
     * Effectue la multiplication élément par élément de deux tensors.
     *
     * @param other Le Tensor à multiplier.
     * @return Un nouveau Tensor résultant de la multiplication élément par élément.
     */
    public Tensor multiply(Tensor other) {
        if (this.rows != other.rows || this.cols != other.cols) {
            throw new IllegalArgumentException("Dimensions must be the same for multiplication.");
        }
        Tensor result = new Tensor(this.rows, this.cols);
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                result.set(i, j, this.get(i, j) * other.get(i, j));
            }
        }
        return result;
    }

    /**
     * Effectue la multiplication d'un Tensor avec un scalaire.
     *
     * @param scalar Le scalaire à multiplier.
     * @return Un nouveau Tensor résultant de la multiplication par le scalaire.
     */
    public Tensor multiply(double scalar) {
        Tensor result = new Tensor(this.rows, this.cols);
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                result.set(i, j, this.get(i, j) * scalar);
            }
        }
        return result;
    }

    /**
     * Effectue la transposition du Tensor (échanger les lignes et les colonnes).
     *
     * @return Le Tensor transposé.
     */
    public Tensor transpose() {
        Tensor result = new Tensor(this.cols, this.rows);
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                result.set(j, i, this.get(i, j));
            }
        }
        return result;
    }

    /**
     * Applique une fonction d'activation sur tous les éléments du Tensor.
     * Par exemple, ReLU ou Sigmoid.
     *
     * @param activation La fonction d'activation à appliquer.
     */
    public void applyActivation(ActivationFunction activation) {
        for (int i = 0; i < this.rows; i++) {
            for (int j = 0; j < this.cols; j++) {
                double value = this.get(i, j);
                this.set(i, j, activation.apply(value));
            }
        }
    }

    /**
     * Représentation sous forme de chaîne de caractères de ce Tensor.
     *
     * @return La représentation textuelle du Tensor.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rows; i++) {
            sb.append(Arrays.toString(data[i])).append("\n");
        }
        return sb.toString();
    }

}
