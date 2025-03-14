package io.nirahtech.fragments.artificialintelligence.fuzzylogic;

import java.util.List;

/**
 * Représente une variable linguistique.
 * 
 * Une variable linguistique est un concept utilisé dans les systèmes de logique floue pour modéliser une caractéristique
 * ou un paramètre qui peut prendre différentes valeurs linguistiques. Chaque valeur linguistique est associée à un nom
 * et à un ensemble flou, qui définit les degrés d'appartenance aux différentes catégories.
 * 
 * Par exemple, une variable linguistique pourrait être "Température" qui peut avoir des valeurs linguistiques comme
 * "Basse", "Moyenne" et "Haute", chacune avec un ensemble flou qui décrit les degrés d'appartenance pour différentes
 * températures.
 * 
 * @param name Name
 * @param minValue MinValue
 * @param maxValue Max Value
 * @param values values
 * 
 * @see LinguisticValue
 * @see FuzzySet
 */
public record LinguisticVariable(String name, double minValue, double maxValue, List<LinguisticValue> values) {

    /**
     * Ajoute une valeur linguistique à la variable linguistique.
     * 
     * @param variable La valeur linguistique à ajouter.
     */
    public void addLinguisticValue(LinguisticValue variable) {
        values.add(variable);
    }

    /**
     * Ajoute une valeur linguistique à la variable linguistique en spécifiant un nom et un ensemble flou.
     * 
     * @param name Le nom de la valeur linguistique à ajouter (par exemple, "Haute température").
     * @param set L'ensemble flou qui définit les degrés d'appartenance de cette valeur linguistique.
     */
    public void addLinguisticValue(String name, FuzzySet set) {
        values.add(new LinguisticValue(name, set));
    }

    /**
     * Efface toutes les valeurs linguistiques associées à cette variable.
     */
    public void clearValues() {
        values.clear();
    }

    /**
     * Recherche une valeur linguistique par son nom.
     * 
     * @param name Le nom de la valeur linguistique à rechercher.
     * @return La valeur linguistique correspondante si elle est trouvée, sinon `null`.
     */
    public LinguisticValue findValueByName(String name) {
        for (LinguisticValue variable : values) {
            if (variable.name().equalsIgnoreCase(name)) {
                return variable;
            }
        }
        return null;
    }
}
