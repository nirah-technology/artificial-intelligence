package io.nirahtech.fragments.artificialintelligence.fuzzylogic;

/**
 * Représente une valeur linguistique associée à un nom et à un ensemble flou.
 * 
 * Une valeur linguistique est un concept utilisé dans les systèmes de logique floue pour associer un nom à un ensemble flou. 
 * Ce nom représente une catégorie ou une caractéristique, tandis que l'ensemble flou est un ensemble qui permet de décrire des 
 * valeurs possibles pour cette caractéristique avec des degrés d'appartenance.
 * 
 * Par exemple, une valeur linguistique pourrait être "Haute température" où l'ensemble flou représente les températures 
 * qui peuvent être considérées comme "hautes", en fonction du contexte (e.g., un ensemble flou en forme de triangle ou de trapèze).
 * 
 * @param name name
 * @param fuzzySet fuzzySet
 * 
 * @see FuzzySet
 */
public record LinguisticValue(String name, FuzzySet fuzzySet) {

    /**
     * Calcule la valeur d'appartenance d'une valeur numérique à cet ensemble flou.
     * 
     * Cette méthode utilise l'ensemble flou associé à la valeur linguistique pour calculer 
     * le degré d'appartenance de la valeur numérique spécifiée à l'ensemble flou. Le résultat est un nombre 
     * entre 0 et 1, où 1 indique que la valeur appartient totalement à l'ensemble flou, 
     * et 0 indique qu'elle n'y appartient pas du tout.
     * 
     * @param value La valeur numérique dont on souhaite calculer le degré d'appartenance à l'ensemble flou.
     * @return La valeur d'appartenance de la valeur donnée à l'ensemble flou. Un résultat de 1 signifie une appartenance totale, 
     *         tandis qu'un résultat de 0 signifie aucune appartenance.
     */
    public double computeMembershipValue(double value) {
        return fuzzySet.computeMembershipValue(value);
    }
}
