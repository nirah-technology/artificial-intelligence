package io.nirahtech.artificialintelligence.fuzzylogic;

/**
 * La classe <code>NumericValue</code> représente une valeur numérique associée à une variable linguistique dans un système flou.
 * <p>
 * Elle permet d'associer une valeur numérique (crisp) à une variable linguistique donnée. 
 * Cette valeur numérique peut être utilisée dans des calculs flous pour déterminer à quel degré cette valeur appartient 
 * à un ensemble flou spécifique, en fonction des ensembles flous définis pour la variable linguistique.
 * </p>
 * 
 * @author [Votre Nom]
 * @version 1.0
 * @since 2025-03-12
 */
public class NumericValue {
    private final LinguisticVariable variable;
    private final double value;

    /**
     * Crée une nouvelle instance de valeur numérique associée à une variable linguistique.
     * <p>
     * Ce constructeur permet de définir une valeur numérique et de l'associer à une variable linguistique.
     * </p>
     * 
     * @param variable La variable linguistique à laquelle la valeur numérique est associée.
     * @param value La valeur numérique (crisp) à associer à la variable linguistique.
     * @throws IllegalArgumentException si <code>variable</code> est null.
     */
    public NumericValue(LinguisticVariable variable, double value) {
        if (variable == null) {
            throw new IllegalArgumentException("La variable linguistique ne peut pas être null.");
        }
        this.variable = variable;
        this.value = value;
    }

    /**
     * Récupère la variable linguistique associée à cette valeur numérique.
     * <p>
     * Cette méthode permet d'obtenir la variable linguistique à laquelle la valeur numérique est associée,
     * afin de comprendre dans quel contexte cette valeur numérique est utilisée.
     * </p>
     * 
     * @return La variable linguistique associée à cette valeur numérique.
     */
    public LinguisticVariable getVariable() {
        return variable;
    }

    /**
     * Récupère la valeur numérique (crisp) associée à la variable linguistique.
     * <p>
     * Cette méthode permet d'obtenir la valeur numérique réelle associée à la variable linguistique, 
     * qui peut être utilisée dans des calculs ou des évaluations au sein du système flou.
     * </p>
     * 
     * @return La valeur numérique associée à la variable linguistique.
     */
    public double getValue() {
        return value;
    }
}
