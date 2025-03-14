package io.nirahtech.fragments.artificialintelligence.fuzzylogic;

/**
 * Enregistrement permettant d'associer une variable linguistique à une valeur numérique.
 * 
 * Cet enregistrement est utilisé pour lier une valeur numérique à une variable linguistique dans le cadre de la logique floue.
 * Il permet de stocker et d'accéder à la valeur d'une variable dans un système flou en lien avec une valeur réelle (numérique).
 * 
 * Un exemple typique d'utilisation pourrait être de lier une variable linguistique telle que "Température" avec une valeur
 * réelle comme 25.5°C dans un contexte d'inférence floue.
 * 
 * @param variable Variable
 * @param value Value
 * 
 * @see LinguisticVariable
 */
public record NumericValue(LinguisticVariable variable, double value) {

}
