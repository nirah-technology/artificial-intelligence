package io.nirahtech.artificialintelligence.fuzzylogic;

/**
 * La classe <code>TriangleFuzzySet</code> représente un ensemble flou de type triangulaire, 
 * où le degré d'appartenance augmente de 0 à 1 puis redescend de 1 à 0. Ce type d'ensemble flou est souvent utilisé pour 
 * modéliser des concepts où l'on veut une transition nette, avec un pic de valeur au sommet du triangle.
 * <p>
 * Cette forme triangulaire est couramment utilisée dans les systèmes flous pour modéliser des phénomènes 
 * où un paramètre atteint une valeur maximale à un certain point, puis diminue de manière symétrique de part et d'autre.
 * </p>
 * 
 * @author [Votre Nom]
 * @version 1.0
 * @since 2025-03-12
 */
public class TriangleFuzzySet extends FuzzySet {

    /**
     * Crée un ensemble flou de type triangulaire. L'ensemble est défini par un intervalle allant de 
     * <code>min</code> à <code>max</code>, avec un plateau de 0 à <code>startOfTheBase</code>, 
     * une montée à 1 à partir de <code>startOfTheBase</code> jusqu'au sommet du triangle à <code>vertex</code>,
     * et une descente symétrique de 1 à 0 à partir de <code>vertex</code> jusqu'à <code>endOfTheBase</code>.
     * <p>
     * Ce modèle triangulaire est utilisé pour décrire des phénomènes où la valeur d'appartenance est maximale 
     * à un certain point (le sommet) et diminue de manière linéaire des deux côtés.
     * </p>
     * 
     * @param min La valeur minimale de l'ensemble flou, où le degré d'appartenance est 0.
     * @param max La valeur maximale de l'ensemble flou, où le degré d'appartenance est également 0.
     * @param startOfTheBase La valeur où commence la base du triangle, avec un degré d'appartenance de 0.
     * @param vertex La valeur du sommet du triangle, où le degré d'appartenance atteint son maximum (1).
     * @param endOfTheBase La valeur où se termine la base du triangle, avec un degré d'appartenance de 0.
     * @throws IllegalArgumentException si les paramètres ne sont pas valides (par exemple, si <code>min</code> est supérieur à <code>max</code>).
     */
    public TriangleFuzzySet(double min, double max, double startOfTheBase, double vertex, double endOfTheBase) {
        super(min, max);
        this.add(min, 0);                // Le minimum a un degré d'appartenance de 0.
        this.add(startOfTheBase, 0);     // Le début de la base a un degré d'appartenance de 0.
        this.add(vertex, 1);             // Le sommet du triangle a un degré d'appartenance de 1.
        this.add(endOfTheBase, 0);       // La fin de la base a un degré d'appartenance de 0.
        this.add(max, 0);                // Le maximum a un degré d'appartenance de 0.
    }
}
