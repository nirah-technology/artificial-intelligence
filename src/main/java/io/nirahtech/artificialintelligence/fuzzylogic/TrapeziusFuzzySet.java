package io.nirahtech.artificialintelligence.fuzzylogic;

/**
 * La classe <code>TrapeziusFuzzySet</code> représente un ensemble flou de type trapézoïdal avec deux plateaux de valeur maximale.
 * Cet ensemble flou est défini par un intervalle allant de <code>min</code> à <code>max</code>, et est caractérisé par la présence
 * de deux zones de plateau où le degré d'appartenance est maximal (1), séparées par un intervalle où il varie de 0 à 1.
 * <p>
 * Cette forme est utilisée pour modéliser des ensembles flous où une certaine plage de valeurs a une appartenance maximale, puis
 * redescend à zéro. La fonction trapézoïdale est souvent utilisée dans les systèmes flous pour décrire des comportements graduels
 * avec des zones de stabilité avant et après une transition.
 * </p>
 * 
 * @author [Votre Nom]
 * @version 1.0
 * @since 2025-03-12
 */
public class TrapeziusFuzzySet extends FuzzySet {

    /**
     * Crée un ensemble flou de type trapézoïdal avec deux plateaux de valeur maximale (1).
     * L'ensemble est défini par un intervalle allant de <code>min</code> à <code>max</code>, avec un plateau de 0 à
     * <code>startOfBase</code>, un plateau de 1 entre <code>startOfShelf</code> et <code>endOfShelf</code>, puis
     * un autre plateau de 0 entre <code>endOfBase</code> et <code>max</code>.
     * <p>
     * Cette forme est idéale pour modéliser des concepts où une transition se fait entre deux zones de valeurs, par exemple,
     * une variation progressive d'un paramètre.
     * </p>
     * 
     * @param min La valeur minimale de l'ensemble flou, où le degré d'appartenance est 0.
     * @param max La valeur maximale de l'ensemble flou, où le degré d'appartenance est également 0.
     * @param startOfBase La valeur à laquelle commence le plateau de 0.
     * @param startOfShelf La valeur à laquelle le degré d'appartenance commence à être 1.
     * @param endOfShelf La valeur à laquelle le degré d'appartenance atteint à nouveau 1 avant de redescendre.
     * @param endOfBase La valeur à laquelle le plateau de 1 se termine et où l'appartenance redevient 0.
     * @throws IllegalArgumentException si les paramètres ne sont pas valides (par exemple, si <code>min</code> est supérieur à <code>max</code>).
     */
    public TrapeziusFuzzySet(double min, double max, double startOfBase, double startOfShelf, double endOfShelf, double endOfBase) {
        super(min, max);
        this.add(min, 0);                // Le minimum a un degré d'appartenance de 0.
        this.add(startOfBase, 0);        // Le début du plateau à 0.
        this.add(startOfShelf, 1);       // Le début du plateau à 1.
        this.add(endOfShelf, 1);         // La fin du plateau à 1.
        this.add(endOfBase, 0);          // La fin du plateau à 0.
        this.add(max, 0);                // Le maximum a un degré d'appartenance de 0.
    }
}
