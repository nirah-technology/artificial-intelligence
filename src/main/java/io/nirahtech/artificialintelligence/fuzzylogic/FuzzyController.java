package io.nirahtech.artificialintelligence.fuzzylogic;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * La classe {@code FuzzyController} représente un contrôleur flou qui gère les variables linguistiques, les règles floues et les valeurs numériques
 * dans un système de logique floue. Elle permet de définir des entrées et sorties floues, d'ajouter des règles floues et de résoudre le problème flou en 
 * appliquant les règles au problème en cours.
 * 
 * Ce contrôleur flou est utilisé pour résoudre des problèmes où les variables sont imprécises ou incertaines, en utilisant des valeurs floues et des règles
 * basées sur la logique floue.
 * 
 * @author Nicolas
 * @version 1.0
 */
public class FuzzyController {
    /**
     * Nom du contrôleur flou.
     */
    private final String name;

    /**
     * Liste des variables d'entrée du contrôleur flou.
     */
    private final List<LinguisticVariable> inputs;

    /**
     * Variable de sortie du contrôleur flou.
     */
    private LinguisticVariable output;

    /**
     * Liste des règles floues définies pour ce contrôleur.
     */
    private final List<FuzzyRule> rules;

    /**
     * Liste des valeurs numériques représentant les données du problème à résoudre.
     */
    private final List<NumericValue> problem;

    /**
     * Constructeur pour créer un nouveau contrôleur flou.
     * 
     * @param name Le nom du contrôleur flou.
     */
    public FuzzyController(final String name) {
        this.name = name;
        this.inputs = new ArrayList<>();
        this.rules = new ArrayList<>();
        this.problem = new ArrayList<>();
    }

    /**
     * Ajoute une variable d'entrée au contrôleur flou.
     * 
     * @param inputVariable La variable linguistique à ajouter en tant qu'entrée.
     */
    public void addInputVariable(final LinguisticVariable inputVariable) {
        this.inputs.add(inputVariable);
    }

    /**
     * Définit la variable de sortie pour ce contrôleur flou.
     * 
     * @param outputVariable La variable linguistique à définir comme sortie.
     */
    public void setOutputVariable(final LinguisticVariable outputVariable) {
        this.output = outputVariable;
    }

    /**
     * Ajoute une règle floue au contrôleur.
     * 
     * @param rule La règle floue à ajouter.
     */
    public void addRule(final FuzzyRule rule) {
        this.rules.add(rule);
    }

    /**
     * Ajoute une règle floue au contrôleur en utilisant une chaîne de caractères représentant la règle.
     * La règle doit être sous la forme "IF <condition> THEN <conclusion>".
     * 
     * @param ruleAsString La chaîne de caractères représentant la règle floue.
     */
    public void addRule(final String ruleAsString) {
        this.rules.add(FuzzyRule.parseString(ruleAsString, this));
    }

    /**
     * Ajoute une valeur numérique associée à une variable linguistique au problème.
     * 
     * @param variable La variable linguistique pour laquelle la valeur est ajoutée.
     * @param value La valeur numérique à ajouter.
     */
    public void addNumericValue(LinguisticVariable variable, double value) {
        this.problem.add(new NumericValue(variable, value));
    }

    /**
     * Réinitialise les valeurs numériques du problème, en effaçant toutes les données associées.
     */
    public void resetNumericValues() {
        this.problem.clear();
    }

    /**
     * Recherche une variable linguistique par son nom, dans les entrées ou dans la sortie.
     * 
     * @param name Le nom de la variable à rechercher.
     * @return Un {@link Optional} contenant la variable trouvée, ou un {@link Optional#empty()} si aucune variable n'est trouvée.
     */
    public Optional<LinguisticVariable> findVariableByName(final String name) {
        return inputs.stream()
                .filter(variable -> variable.getName().equalsIgnoreCase(name))
                .findFirst()
                .or(() -> Optional.ofNullable(output).filter(v -> v.getName().equalsIgnoreCase(name)));
    }

    /**
     * Résout le problème flou en appliquant toutes les règles floues au problème en cours.
     * La résolution consiste à calculer l'ensemble flou résultat pour la variable de sortie, en
     * utilisant les règles floues et les valeurs numériques du problème.
     * 
     * @return La valeur crisp obtenue en calculant le barycentre de l'ensemble flou résultant.
     */
    public double solve() {
        FuzzySet fuzzySetResult = new FuzzySet(this.output.getMin(), this.output.getMax());

        // TODO - [NME] - Vérifier le livre
        fuzzySetResult.add(this.output.getMin(), 0);
        fuzzySetResult.add(this.output.getMax(), 0);

        for (FuzzyRule rule : this.rules) {
            FuzzySet set = rule.apply(this.problem);
            fuzzySetResult = fuzzySetResult.or(set);
        }

        return fuzzySetResult.computeBaryCenter();
    }

    @Override
    public String toString() {
        return "FuzzyController [name=" + name + ", inputs=" + inputs + ", output=" + output + ", rules=" + rules
                + ", problem=" + problem + "]";
    }

    

}
