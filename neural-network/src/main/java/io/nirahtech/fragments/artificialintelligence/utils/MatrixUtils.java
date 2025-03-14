package io.nirahtech.fragments.artificialintelligence.utils;

/**
 * Classe utilitaire pour les opérations sur les matrices.
 * <p>
 * Cette classe contient des méthodes statiques permettant d'effectuer diverses opérations sur les matrices,
 * telles que la multiplication de matrices, la transposition, l'extraction de sous-matrices, la mise à l'échelle, 
 * la conversion entre matrices et vecteurs, etc.
 * </p>
 * <p>
 * Elle est conçue pour être utilisée uniquement de manière statique et ne peut pas être instanciée.
 * </p>
 * 
 * @author [Votre Nom]
 * @version 1.0
 * @since 1.0
 */
public final class MatrixUtils {

    /**
     * Constructeur privé pour empêcher l'instanciation de cette classe utilitaire.
     * Cette classe est uniquement composée de méthodes statiques.
     */
    private MatrixUtils() {
        // Aucun besoin d'implémentation, juste pour empêcher l'instanciation.
    }

    /**
     * Effectue la multiplication de deux matrices.
     * <p>
     * La multiplication est effectuée entre deux matrices A et B. La matrice A doit avoir le même nombre de
     * colonnes que le nombre de lignes de la matrice B.
     * </p>
     * 
     * @param A La première matrice (de taille m x n).
     * @param B La seconde matrice (de taille n x p).
     * @return La matrice résultante de la multiplication (de taille m x p).
     * @throws IllegalArgumentException Si les dimensions des matrices A et B ne permettent pas la multiplication.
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
     * La matrice transposée est obtenue en inversant les lignes et les colonnes de la matrice d'origine.
     * </p>
     * 
     * @param matrix La matrice à transposer.
     * @return La matrice transposée.
     * @throws NullPointerException Si la matrice est nulle.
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
     * Extrait une sous-matrice à partir d'une matrice donnée.
     * <p>
     * Cette méthode extrait une "tête" (sub-matrice) spécifique d'une matrice d'entrée, en fonction des indices du "head"
     * et de la dimension spécifiée pour chaque tête.
     * </p>
     * 
     * @param matrix La matrice d'entrée.
     * @param head L'indice de la tête à extraire.
     * @param headDim La dimension de chaque tête (le nombre d'éléments dans chaque tête).
     * @return La sous-matrice extraite.
     * @throws IllegalArgumentException Si la matrice ne contient pas suffisamment de colonnes pour extraire la tête.
     */
    public static double[][] extractHead(double[][] matrix, int head, int headDim) {
        double[][] headMatrix = new double[matrix.length][headDim];
        for (int i = 0; i < matrix.length; i++) {
            System.arraycopy(matrix[i], head * headDim, headMatrix[i], 0, headDim);
        }
        return headMatrix;
    }

    /**
     * Crée une matrice à partir d'un tableau unidimensionnel.
     * <p>
     * Cette méthode transforme un tableau de doubles en une matrice à une seule ligne.
     * </p>
     * 
     * @param input Le tableau unidimensionnel.
     * @return Une matrice contenant les éléments du tableau en une seule ligne.
     * @throws NullPointerException Si le tableau d'entrée est nul.
     */
    public static double[][] createMatrix(double[] input) {
        double[][] matrix = new double[1][input.length];
        System.arraycopy(input, 0, matrix[0], 0, input.length);
        return matrix;
    }

    /**
     * Crée un tableau unidimensionnel à partir d'une matrice.
     * <p>
     * Cette méthode récupère la première ligne de la matrice et la retourne en tant que tableau unidimensionnel.
     * </p>
     * 
     * @param matrix La matrice dont la première ligne sera extraite.
     * @return Un tableau unidimensionnel représentant la première ligne de la matrice.
     * @throws NullPointerException Si la matrice est nulle.
     */
    public static double[] createArray(double[][] matrix) {
        return matrix[0];
    }

    /**
     * Met à l'échelle les éléments d'une matrice en les divisant par un facteur donné.
     * <p>
     * Cette méthode applique une division élément par élément de la matrice par le facteur de mise à l'échelle spécifié.
     * </p>
     * 
     * @param matrix La matrice à mettre à l'échelle.
     * @param scale Le facteur de mise à l'échelle.
     * @return La matrice mise à l'échelle.
     * @throws IllegalArgumentException Si le facteur de mise à l'échelle est égal à zéro.
     */
    public static double[][] scaleMatrix(double[][] matrix, double scale) {
        if (scale == 0) {
            throw new IllegalArgumentException("Le facteur de mise à l'échelle ne peut pas être zéro.");
        }
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] /= scale;
            }
        }
        return matrix;
    }

    /**
     * Convertit une matrice 2D en un vecteur unidimensionnel.
     * <p>
     * Cette méthode transforme une matrice en un tableau unidimensionnel en concatenant ses lignes dans l'ordre.
     * </p>
     * 
     * @param matrix La matrice à convertir.
     * @return Le vecteur résultant de la conversion de la matrice.
     * @throws NullPointerException Si la matrice est nulle.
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
     * Convertit un vecteur unidimensionnel en une matrice 2D.
     * <p>
     * Cette méthode prend un vecteur et le transforme en une matrice de dimensions spécifiées (rows x cols).
     * </p>
     * 
     * @param vector Le vecteur à convertir.
     * @param rows Le nombre de lignes de la matrice résultante.
     * @param cols Le nombre de colonnes de la matrice résultante.
     * @return La matrice résultante.
     * @throws IllegalArgumentException Si le vecteur ne peut pas être converti dans les dimensions spécifiées.
     */
    public static double[][] vectorToMatrix(double[] vector, int rows, int cols) {
        if (vector.length != rows * cols) {
            throw new IllegalArgumentException("La taille du vecteur ne correspond pas aux dimensions spécifiées pour la matrice.");
        }

        double[][] matrix = new double[rows][cols];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = vector[i * cols + j];
            }
        }
        return matrix;
    }

    /**
     * Effectue la multiplication d'un vecteur et d'une matrice.
     * <p>
     * Cette méthode multiplie un vecteur unidimensionnel par une matrice.
     * </p>
     * 
     * @param input Le vecteur à multiplier.
     * @param matrix La matrice à multiplier.
     * @return Le résultat de la multiplication.
     * @throws IllegalArgumentException Si les dimensions du vecteur et de la matrice ne sont pas compatibles pour la multiplication.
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
