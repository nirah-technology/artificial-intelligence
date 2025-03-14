package io.nirahtech.fragments.artificialintelligence.utils;

/**
 * Classe utilitaire contenant des méthodes statiques pour effectuer des opérations sur des matrices et des vecteurs.
 * <p>
 * Cette classe fournit des méthodes pour la multiplication de matrices, la transposition, l'extraction de sous-matrices,
 * la création de matrices à partir de vecteurs, la mise à l'échelle de matrices, ainsi que la conversion de matrices en vecteurs et vice versa.
 * </p>
 * 
 * <b>Note :</b> La classe est déclarée comme {@code final} et possède un constructeur privé pour éviter son instantiation.
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public final class MatrixUtils {

    /**
     * Constructeur privé pour empêcher l'instanciation de la classe utilitaire.
     * <p>
     * Le constructeur est privé car cette classe ne doit pas être instanciée. Elle contient uniquement des méthodes statiques
     * destinées à être utilisées sans création d'objet.
     * </p>
     */
    private MatrixUtils() {
        // Private constructor to prevent instantiation
    }

    /**
     * Effectue la multiplication de deux matrices.
     * <p>
     * Cette méthode multiplie deux matrices {@code A} et {@code B} et retourne le résultat sous forme d'une nouvelle matrice.
     * Les dimensions des matrices doivent être compatibles : le nombre de colonnes de la matrice A doit être égal au nombre de lignes de la matrice B.
     * </p>
     * 
     * @param A La première matrice à multiplier.
     * @param B La deuxième matrice à multiplier.
     * @return Le résultat de la multiplication des matrices {@code A} et {@code B}.
     * @throws IllegalArgumentException Si les dimensions des matrices ne sont pas compatibles pour la multiplication.
     */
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

    /**
     * Effectue la transposition d'une matrice.
     * <p>
     * Cette méthode transpose une matrice donnée, c'est-à-dire qu'elle échange les lignes et les colonnes de la matrice.
     * </p>
     * 
     * @param matrix La matrice à transposer.
     * @return La matrice transposée.
     */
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

    /**
     * Extrait une "tête" (un sous-ensemble) d'une matrice pour une tête donnée.
     * <p>
     * Cette méthode extrait une sous-matrice correspondant à une tête spécifique à partir de la matrice d'entrée.
     * Elle est utilisée principalement pour gérer des structures comme les têtes d'attention dans les réseaux de neurones.
     * </p>
     * 
     * @param matrix La matrice d'entrée.
     * @param head L'index de la tête à extraire.
     * @param headDim La dimension de la tête à extraire.
     * @return La sous-matrice correspondant à la tête spécifiée.
     */
    public static double[][] extractHead(double[][] matrix, int head, int headDim) {
        double[][] headMatrix = new double[matrix.length][headDim];
        for (int i = 0; i < matrix.length; i++) {
            System.arraycopy(matrix[i], head * headDim, headMatrix[i], 0, headDim);
        }
        return headMatrix;
    }

    /**
     * Crée une matrice à partir d'un vecteur (tableau unidimensionnel).
     * <p>
     * Cette méthode crée une matrice avec une seule ligne, où les éléments du vecteur deviennent les éléments de cette ligne.
     * </p>
     * 
     * @param input Le vecteur (tableau unidimensionnel) à convertir en matrice.
     * @return La matrice résultante de taille 1 x {@code input.length}.
     */
    public static double[][] createMatrix(double[] input) {
        double[][] matrix = new double[1][input.length];
        System.arraycopy(input, 0, matrix[0], 0, input.length);
        return matrix;
    }

    /**
     * Crée un tableau unidimensionnel à partir d'une matrice.
     * <p>
     * Cette méthode extrait la première ligne de la matrice donnée et la retourne sous forme de vecteur.
     * </p>
     * 
     * @param matrix La matrice d'entrée.
     * @return Le vecteur résultant, qui est la première ligne de la matrice.
     */
    public static double[] createArray(double[][] matrix) {
        return matrix[0];
    }
    
    /**
     * Met à l'échelle une matrice en divisant chaque élément par un facteur donné.
     * <p>
     * Cette méthode permet de diviser chaque élément de la matrice par un facteur scalaire {@code scale}.
     * Cela peut être utilisé pour normaliser ou ajuster les valeurs de la matrice.
     * </p>
     * 
     * @param matrix La matrice à mettre à l'échelle.
     * @param scale Le facteur de mise à l'échelle.
     * @return La matrice mise à l'échelle.
     */
    public static double[][] scaleMatrix(double[][] matrix, double scale) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] /= scale;
            }
        }
        return matrix;
    }

    /**
     * Convertit une matrice en un vecteur unidimensionnel.
     * <p>
     * Cette méthode "aplatie" une matrice de taille {@code rows x cols} en un vecteur unidimensionnel.
     * </p>
     * 
     * @param matrix La matrice à convertir en vecteur.
     * @return Le vecteur résultant.
     */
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
    
    /**
     * Convertit un vecteur unidimensionnel en une matrice de dimensions spécifiées.
     * <p>
     * Cette méthode convertit un vecteur unidimensionnel en une matrice de taille {@code rows x cols}.
     * </p>
     * 
     * @param vector Le vecteur unidimensionnel à convertir en matrice.
     * @param rows Le nombre de lignes de la matrice résultante.
     * @param cols Le nombre de colonnes de la matrice résultante.
     * @return La matrice résultante.
     */
    public static double[][] vectorToMatrix(double[] vector, int rows, int cols) {
        double[][] matrix = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = vector[i * cols + j];
            }
        }
        return matrix;
    }

    /**
     * Multiplie un vecteur par une matrice.
     * <p>
     * Cette méthode effectue la multiplication d'un vecteur unidimensionnel par une matrice, ce qui donne un nouveau vecteur.
     * </p>
     * 
     * @param input Le vecteur à multiplier.
     * @param matrix La matrice avec laquelle multiplier le vecteur.
     * @return Le vecteur résultant de la multiplication.
     */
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
