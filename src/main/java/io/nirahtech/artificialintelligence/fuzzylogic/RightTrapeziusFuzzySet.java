package io.nirahtech.artificialintelligence.fuzzylogic;

/**
 * La classe <code>RightTrapeziusFuzzySet</code> représente un ensemble flou spécifique utilisant une fonction de type trapézoïdal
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
public class RightTrapeziusFuzzySet extends FuzzySet {

    /**
     * Crée un ensemble flou de type trapézoïdal pour le muscle trapèze droit.
     * L'ensemble est défini par un intervalle allant de <code>min</code> à <code>max</code>,
     * avec un plateau inférieur entre <code>min</code> et <code>endLowShelf</code>, 
     * et un plateau supérieur entre <code>startHighShelf</code> et <code>max</code>.
     * La forme de cet ensemble est définie de manière à ce que le degré d'appartenance est nul (0)
     * entre <code>min</code> et <code>endLowShelf</code>, augmente jusqu'à 1 à partir de <code>startHighShelf</code>, 
     * et reste à 1 jusqu'à <code>max</code>.
     * <p>
     * Ce comportement trapézoïdal est utile pour modéliser des ensembles flous ayant un
     * comportement non linéaire entre les bornes définies.
     * </p>
     * 
     * @param min Le minimum de l'ensemble flou, où l'appartenance est nulle (0).
     * @param max Le maximum de l'ensemble flou, où l'appartenance est maximale (1).
     * @param endLowShelf La valeur à laquelle l'appartenance est nulle (0) avant de commencer à augmenter.
     * @param startHighShelf La valeur à partir de laquelle l'appartenance atteint 1, puis reste à 1 jusqu'à <code>max</code>.
     * @throws IllegalArgumentException si les paramètres ne sont pas valides (par exemple, si <code>min</code> est supérieur à <code>max</code>).
     */
    public RightTrapeziusFuzzySet(double min, double max, double endLowShelf, double startHighShelf) {
        super(min, max);
        this.add(min, 0);                  // La valeur min a un degré d'appartenance de 0.
        this.add(endLowShelf, 0);          // Le point d'achèvement du plateau inférieur à un degré d'appartenance de 0.
        this.add(startHighShelf, 1);       // Le début du plateau supérieur avec un degré d'appartenance de 1.
        this.add(max, 1);                  // La valeur max a un degré d'appartenance de 1.
    }
}
