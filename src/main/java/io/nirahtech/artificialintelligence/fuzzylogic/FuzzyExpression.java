package io.nirahtech.artificialintelligence.fuzzylogic;

/**
 * La classe {@code FuzzyExpression} représente une expression floue qui associe une variable linguistique
 * à une valeur linguistique. Elle permet de décrire une relation entre une variable et une valeur linguistique
 * utilisée dans les règles floues pour exprimer des conditions.
 * 
 * Une expression floue est typiquement utilisée dans la définition des règles floues, où une variable
 * linguistique est associée à une valeur linguistique pour créer une condition sous forme de règle.
 * 
 * Par exemple, une expression floue pourrait être "Température est Haute" dans le cadre d'une règle floue.
 * 
 * @author Nicolas
 * @version 1.0
 */
public class FuzzyExpression {
    /**
     * La variable linguistique à laquelle cette expression floue se réfère.
     */
    private final LinguisticVariable variable;

    /**
     * Le nom de la valeur linguistique associée à la variable linguistique dans cette expression floue.
     */
    private final String linguisticValueName;

    /**
     * Constructeur pour créer une nouvelle expression floue.
     * 
     * @param variable La variable linguistique à laquelle la valeur linguistique est associée.
     * @param linguisticValueName Le nom de la valeur linguistique associée à la variable.
     */
    public FuzzyExpression(LinguisticVariable variable, String linguisticValueName) {
        this.variable = variable;
        this.linguisticValueName = linguisticValueName;
    }

    /**
     * Retourne la variable linguistique associée à cette expression floue.
     * 
     * @return La variable linguistique.
     */
    public LinguisticVariable getVariable() {
        return variable;
    }

    /**
     * Retourne le nom de la valeur linguistique associée à cette expression floue.
     * 
     * @return Le nom de la valeur linguistique.
     */
    public String getLinguisticValueName() {
        return linguisticValueName;
    }

    @Override
    public String toString() {
        return "FuzzyExpression [variable=" + variable + ", linguisticValueName=" + linguisticValueName + "]";
    }

    
}
