package io.nirahtech.fragments.artificialintelligence.expertsystem.rulebuilder;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Question;
import io.nirahtech.fragments.artificialintelligence.expertsystem.Rule;

/**
 * Constructeur de contexte de règles pour un système expert.
 * <p>
 * Cette classe permet de structurer la création et l'organisation des règles
 * en définissant des questions et en assurant l'unicité des priorités associées.
 * Elle fournit un mécanisme permettant d'établir des relations conditionnelles
 * entre les règles définies.
 * </p>
 * <p>
 * Un contexte de règles est constitué d'énoncés ({@code statements}) qui sont
 * construits progressivement lors de l'ajout de nouvelles conditions et variables.
 * </p>
 * 
 * @author Votre Nom
 * @version 1.0
 * @since 1.0
 */
public class ScopedRulesContextBuilder {
    
    /**
     * Stocke les priorités déjà assignées à chaque question afin d'assurer leur unicité.
     */
    private static final Map<Question, Set<Integer>> PRIORITIES_PER_QUESTION = new HashMap<>();

    /**
     * Liste des énoncés de règles en cours de construction.
     */
    private final List<String> statements;

    private final List<Rule> rules;
    
    /**
     * Constructeur par défaut.
     * <p>
     * Initialise une nouvelle instance avec une liste vide d'énoncés de règles.
     * </p>
     */
    ScopedRulesContextBuilder() {
        this.statements = new ArrayList<>();
        this.rules = new ArrayList<>();
    }

    /**
     * Ajoute une nouvelle question au contexte de règles avec une priorité spécifique.
     * <p>
     * Cette méthode garantit qu'une même question ne peut pas avoir deux règles de priorité identique.
     * Elle initialise également un {@link VariableBuilder} permettant d'ajouter des variables
     * et conditions à la règle en cours de construction.
     * </p>
     * 
     * @param priority La priorité de la question dans la règle.
     * @param question La question à évaluer dans le cadre de cette règle.
     * @return Une instance de {@link VariableBuilder} permettant d'ajouter des conditions à la règle.
     * @throws IllegalArgumentException Si une règle avec la même priorité existe déjà pour cette question.
     * @throws NullPointerException Si {@code priority} ou {@code question} est {@code null}.
     */
    public final VariableBuilder askQuestion(final int priority, final Question question) {
        Objects.requireNonNull(priority);
        Objects.requireNonNull(question);
        
        final Set<Integer> priorities;
        if (PRIORITIES_PER_QUESTION.containsKey(question)) {
            priorities = PRIORITIES_PER_QUESTION.get(question);
            if (priorities.contains(priority)) {
                throw new IllegalArgumentException("Priority must be unique");
            }
        } else {
            priorities = new HashSet<>();
            PRIORITIES_PER_QUESTION.put(question, priorities);
        }
        priorities.add(priority);
        
        final VariableBuilder variableBuilder = VariableBuilder.newInstance(this.statements, question, this);
        final String ruleOrder = String.format("R%s : ", priority);
        this.statements.add(ruleOrder);
        this.statements.add("IF (");
        return variableBuilder;
    }

    public List<Rule> buildRules() {
        return this.rules;
    }

    ScopedRulesContextBuilder addRule(Rule rule) {
        this.rules.add(rule);
        return this;
    }
}