package io.nirahtech.fragments.artificialintelligence.fuzzylogic;

/**
 * Représente une expression floue de type "Variable IS Valeur".
 * Elle associe une variable linguistique à une valeur linguistique spécifique.
 * 
 * Exemple : une expression floue pourrait être "Température IS Haute", où "Température" est une variable 
 * linguistique et "Haute" est une valeur linguistique associée à cette variable.
 * 
 * @param variable Variable
 * @param linguisticValueName linguisticValueName
 */
public record FuzzyExpression(LinguisticVariable variable, String linguisticValueName) {

}
