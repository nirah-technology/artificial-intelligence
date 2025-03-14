package io.nirahtech.fragments.artificialintelligence.fuzzylogic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Représente un système flou complet, incluant la gestion des variables linguistiques, des règles floues,
 * et la résolution d'un problème flou.
 * Ce système permet de définir des variables d'entrée, une variable de sortie, des règles floues, 
 * et de résoudre un problème en appliquant ces règles.
 */
public final class FuzzyLogicSystem {
    
    /**
     * Crée une instance du système flou avec le nom spécifié.
     * 
     * @param systemName Le nom du système flou.
     * @return Une nouvelle instance de {@link FuzzyLogicSystem}.
     */
    public static FuzzyLogicSystem create(final String systemName) {
        return new FuzzyLogicSystem(systemName);
    }

    /**
     * Le contrôleur responsable de la gestion du système flou.
     */
    private final Controller controller;

    /**
     * Cache des variables linguistiques d'entrée, indexées par leur nom.
     */
    private final Map<String, LinguisticVariable> linguisticVariablesCache;

    /**
     * Cache des règles floues, indexées par leur clé.
     */
    private final Map<String, FuzzyRule> fuzzyRulesCache;


    /**
     * Constructeur privé de la classe {@link FuzzyLogicSystem}.
     * 
     * @param name Le nom du système flou.
     * @throws NullPointerException si le nom est nul.
     */
    private FuzzyLogicSystem(final String name) {
        Objects.requireNonNull(name, "Le nom du système flou ne peut pas être nul.");
        this.controller = new Controller(name);
        this.linguisticVariablesCache = new HashMap<>();
        this.fuzzyRulesCache = new HashMap<>();
    }

    /**
     * Ajoute une variable linguistique d'entrée au système flou.
     * 
     * @param variableName Le nom de la variable d'entrée.
     * @param minRangeValue La valeur minimale de la plage de la variable.
     * @param maxRangeValue La valeur maximale de la plage de la variable.
     * @throws IllegalArgumentException si une variable d'entrée avec le même nom existe déjà.
     */
    public void addInputVariable(String variableName, final double minRangeValue, final double maxRangeValue) {
        variableName = variableName.strip().toUpperCase();
        if (this.linguisticVariablesCache.containsKey(variableName)) {
            throw new IllegalArgumentException("La variable d'entrée '" + variableName + "' existe déjà.");
        }
        LinguisticVariable variable = new LinguisticVariable(variableName, minRangeValue, maxRangeValue, new ArrayList<>());
        this.linguisticVariablesCache.put(variableName, variable);
        this.controller.addInputVariable(variable);
    }

    /**
     * Ajoute une valeur linguistique spécifique à une variable d'entrée.
     * 
     * @param variableName Le nom de la variable d'entrée.
     * @param valueName Le nom de la valeur linguistique.
     * @param scopedValue La valeur floue associée à la valeur linguistique.
     * @throws IllegalArgumentException si la variable d'entrée n'existe pas.
     */
    public void addScopedValueToInputVariable(String variableName, String valueName, final FuzzySet scopedValue) {
        variableName = variableName.strip().toUpperCase();
        valueName = valueName.strip().toUpperCase();
        if (!this.linguisticVariablesCache.containsKey(variableName)) {
            throw new IllegalArgumentException("La variable d'entrée '" + variableName + "' n'existe pas.");
        }
        this.linguisticVariablesCache.get(variableName).addLinguisticValue(valueName, scopedValue);
    }

    /**
     * Définit la variable de sortie du système flou.
     * 
     * @param variableName Le nom de la variable de sortie.
     * @param minRangeValue La valeur minimale de la plage de la variable.
     * @param maxRangeValue La valeur maximale de la plage de la variable.
     * @throws IllegalArgumentException si une variable de sortie avec le même nom existe déjà.
     */
    public void setOutputVariable(String variableName, final double minRangeValue, final double maxRangeValue) {
        variableName = variableName.strip().toUpperCase();
        if (this.linguisticVariablesCache.containsKey(variableName)) {
            throw new IllegalArgumentException("La variable de sortie '" + variableName + "' existe déjà.");
        }
        LinguisticVariable variable = new LinguisticVariable(variableName, minRangeValue, maxRangeValue, new ArrayList<>());
        this.linguisticVariablesCache.put(variableName, variable);
        this.controller.setOutputVariable(variable);
    }

    /**
     * Ajoute une valeur linguistique spécifique à une variable de sortie.
     * 
     * @param variableName Le nom de la variable de sortie.
     * @param valueName Le nom de la valeur linguistique.
     * @param scopedValue La valeur floue associée à la valeur linguistique.
     * @throws IllegalArgumentException si la variable de sortie n'existe pas.
     */
    public void addScopedValueToOutputVariable(String variableName, String valueName, final FuzzySet scopedValue) {
        variableName = variableName.strip().toUpperCase();
        valueName = valueName.strip().toUpperCase();
        if (!this.linguisticVariablesCache.containsKey(variableName)) {
            throw new IllegalArgumentException("La variable de sortie '" + variableName + "' n'existe pas.");
        }
        this.linguisticVariablesCache.get(variableName).addLinguisticValue(valueName, scopedValue);
    }

    /**
     * Ajoute une règle floue au système à partir d'une chaîne de caractères.
     * 
     * @param rule La règle floue sous forme de chaîne de caractères.
     * @throws IllegalArgumentException si la règle existe déjà dans le système.
     */
    public void addRule(final String rule) {
        Objects.requireNonNull(rule, "La règle ne peut pas être nulle.");
        String ruleKey = rule.toUpperCase();
        if (this.fuzzyRulesCache.containsKey(ruleKey)) {
            throw new IllegalArgumentException("La règle '" + rule + "' existe déjà.");
        }
        FuzzyRule fuzzyRule = FuzzyRule.parseHumanStringFormat(rule, this.controller);
        this.fuzzyRulesCache.put(ruleKey, fuzzyRule);
        this.controller.addRule(fuzzyRule);
    }

    /**
     * Ajoute une valeur numérique à une variable linguistique pour résoudre un problème.
     * 
     * @param variableName Le nom de la variable linguistique.
     * @param value La valeur numérique à associer à la variable.
     * @throws IllegalArgumentException si la variable n'existe pas.
     */
    public void addNumericValueToResolve(String variableName, double value) {
        variableName = variableName.strip().toUpperCase();
        if (!this.linguisticVariablesCache.containsKey(variableName)) {
            throw new IllegalArgumentException("La variable '" + variableName + "' n'existe pas.");
        }
        final LinguisticVariable variable = this.linguisticVariablesCache.get(variableName);
        this.controller.addNumericValue(variable, value);
    }

    /**
     * Résout le problème flou en appliquant les règles et en calculant le barycentre du résultat.
     * 
     * @return La valeur résultante après la défuzzification.
     */
    public double resolve() {
        return this.controller.resolve();
    }

    /**
     * Réinitialise le problème, permettant de résoudre un nouveau cas.
     */
    public void resetProblem() {
        this.controller.resetProblem();
    }
}
