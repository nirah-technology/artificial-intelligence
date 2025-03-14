package io.nirahtech.fragments.artificialintelligence.fuzzylogic;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant le contrôleur du système flou. 
 * Elle gère les variables linguistiques en entrée et en sortie, ainsi que les règles floues qui 
 * définissent le comportement du système. Elle permet de résoudre le problème posé en appliquant 
 * les règles et en procédant à la défuzzification pour obtenir une valeur numérique en sortie.
 */
final class Controller {
    
    /**
     * Nom du contrôleur.
     */
    private final String name;
    
    /**
     * Liste des variables linguistiques en entrée.
     */
    private final List<LinguisticVariable> inputs;
    
    /**
     * Liste des règles floues à appliquer.
     */
    private final List<FuzzyRule> rules;
    
    /**
     * Liste des valeurs numériques correspondant au problème posé.
     */
    private final List<NumericValue> problem;
    
    /**
     * Variable linguistique de sortie du système flou.
     */
    private LinguisticVariable output;
    
    /**
     * Constructeur de la classe {@link Controller}.
     * 
     * @param name Le nom du contrôleur.
     */
    Controller(String name) {
        this.name = name;
        this.inputs = new ArrayList<>();
        this.rules = new ArrayList<>();
        this.problem = new ArrayList<>();
    }
    
    /**
     * Ajoute une variable linguistique en entrée.
     * 
     * @param variable La variable linguistique à ajouter.
     */
    void addInputVariable(LinguisticVariable variable) {
        inputs.add(variable);
    }
    
    /**
     * Définit la variable linguistique de sortie du système.
     * 
     * @param variable La variable linguistique de sortie à définir.
     */
    void setOutputVariable(LinguisticVariable variable) {
        output = variable;
    }
    
    /**
     * Ajoute une règle floue au système.
     * 
     * @param rule La règle floue à ajouter.
     */
    void addRule(FuzzyRule rule) {
        rules.add(rule);
    }
    
    /**
     * Ajoute une règle floue au système à partir d'un format textuel.
     * Cette méthode permet d'ajouter une règle sous forme de chaîne de caractères.
     * 
     * @param regleStr La règle floue sous forme textuelle.
     */
    void addRule(String regleStr) {
        FuzzyRule rule = FuzzyRule.parseHumanStringFormat(regleStr, this);
        rules.add(rule);
    }
    
    /**
     * Ajoute une valeur numérique à résoudre pour une variable linguistique en entrée.
     * 
     * @param var La variable linguistique à laquelle la valeur est associée.
     * @param value La valeur numérique à ajouter.
     */
    void addNumericValue(LinguisticVariable var, double value) {
        problem.add(new NumericValue(var, value));
    }
    
    /**
     * Remet à zéro le problème en cours, permettant ainsi de passer à une nouvelle résolution.
     */
    void resetProblem() {
        problem.clear();
    }
    
    /**
     * Recherche et retourne une variable linguistique à partir de son nom.
     * 
     * @param name Le nom de la variable linguistique à rechercher.
     * @return La variable linguistique correspondant au nom spécifié, ou {@code null} si elle n'est pas trouvée.
     */
    LinguisticVariable findVariableByName(String name) {
        for (LinguisticVariable variable : inputs) {
            if (variable.name().equalsIgnoreCase(name)) {
                return variable;
            }
        }
        if (output.name().equalsIgnoreCase(name)) {
            return output;
        }
        return null;
    }

    /**
     * 
     * @return
     */
    public String getName() {
        return name;
    }
    
    /**
     * Résout le problème posé en appliquant les règles floues et en effectuant la défuzzification.
     * Le résultat final est calculé en combinant les règles et en utilisant la méthode de barycentre.
     * 
     * @return La valeur résultante après défuzzification.
     */
    double resolve() {
        // Initialisation de l'ensemble flou résultat
        FuzzySet resultat = new FuzzySet(output.minValue(), output.maxValue());
        resultat.add(output.minValue(), 0);
        resultat.add(output.maxValue(), 0);
        
        // Application des règles et modification de l'ensemble flou résultant
        for(FuzzyRule rule : rules) {
            resultat = resultat.or(rule.apply(problem));
        }
        
        // Défuzzification
        return resultat.computeBarycenter();
    }
}
