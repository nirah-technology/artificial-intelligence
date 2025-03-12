package io.nirahtech.artificialintelligence.fuzzylogic;

/**
 * La classe <code>LeftTrapeziusFuzzySet</code> représente un ensemble flou spécifique utilisant une fonction de type trapézoïdal
 * pour décrire un ensemble flou. Cet ensemble flou est caractérisé par un intervalle d'appartenance dont la forme est un trapèze,
 * et qui est couramment utilisé pour modéliser des concepts qui augmentent puis diminuent rapidement, comme un seuil de température,
 * une vitesse, etc.
 * <p>
 * Cette classe est une spécialisation de la classe <code>FuzzySet</code>, et elle est conçue pour manipuler les ensembles flous 
 * qui présentent un comportement typiquement "trapézoïdal", où les degrés d'appartenance augmentent pour atteindre une valeur maximale
 * puis diminuent, créant ainsi la forme d'un trapèze.
 * </p>
 * 
 * @author [Votre Nom]
 * @version 1.0
 * @since 2025-03-12
 */
public class LeftTrapeziusFuzzySet extends FuzzySet {

    /**
     * Crée un ensemble flou de type trapézoïdal pour le muscle trapèze gauche.
     * L'ensemble est défini par un intervalle allant de <code>min</code> à <code>max</code>,
     * avec un plateau supérieur entre <code>min</code> et <code>endHighShelf</code>, 
     * et un plateau inférieur entre <code>startLowShelf</code> et <code>max</code>.
     * La forme de cet ensemble est définie de manière à ce que le degré d'appartenance augmente 
     * jusqu'à atteindre 1, puis reste constant à 1 jusqu'à atteindre <code>endHighShelf</code>, 
     * avant de diminuer à 0 à partir de <code>startLowShelf</code> jusqu'à <code>max</code>.
     * <p>
     * Ce comportement trapézoïdal est utile pour modéliser des ensembles flous ayant un
     * comportement non linéaire entre les bornes définies.
     * </p>
     * 
     * @param min Le minimum de l'ensemble flou, où l'appartenance est maximale (1).
     * @param max Le maximum de l'ensemble flou, où l'appartenance est nulle (0).
     * @param endHighShelf La valeur à laquelle l'appartenance est toujours maximale (1) avant de commencer à diminuer.
     * @param startLowShelf La valeur à partir de laquelle l'appartenance commence à diminuer jusqu'à zéro.
     * @throws IllegalArgumentException si les paramètres ne sont pas valides (par exemple, si <code>min</code> est supérieur à <code>max</code>).
     */
    public LeftTrapeziusFuzzySet(double min, double max, double endHighShelf, double startLowShelf) {
        super(min, max);
        this.add(min, 1);                  // La valeur min a un degré d'appartenance de 1.
        this.add(endHighShelf, 1);         // Le point d'achèvement du plateau supérieur à un degré d'appartenance de 1.
        this.add(startLowShelf, 0);        // Le début du plateau inférieur avec un degré d'appartenance de 0.
        this.add(max, 0);                  // La valeur max a un degré d'appartenance de 0.
    }
}
