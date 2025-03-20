package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.util.ArrayList;
import java.util.List;

/**
 * Le registre des règles dans un système expert.
 * Cette classe permet de gérer un ensemble de règles en fournissant des méthodes
 * pour les ajouter, les supprimer, les récupérer, et les nettoyer.
 * Elle permet de stocker les règles utilisées par le moteur d'inférence
 * dans un système expert.
 * 
 * Exemple :
 * <pre>
 *   RulesRegistry registry = new RulesRegistry();
 *   registry.add(rule);
 *   List<Rule> allRules = registry.getRules();
 * </pre>
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
final class RulesRegistry {
    private final List<Rule> rules;

    /**
     * Crée un nouveau registre de règles vide.
     */
    RulesRegistry() {
        this.rules = new ArrayList<>();
    }

    /**
     * Retourne la liste de toutes les règles dans le registre.
     * 
     * @return Une liste de toutes les règles présentes dans le registre.
     */
    List<Rule> getRules() {
        return rules;
    }

    /**
     * Définit une liste de règles dans le registre.
     * Les règles sont ajoutées à la liste du registre, avec une copie
     * de chaque règle pour éviter toute modification accidentelle de l'extérieur.
     * 
     * @param rules La liste des règles à ajouter au registre.
     */
    void setRules(List<Rule> rules) {
        for (Rule rule : rules) {
            final Rule copy = new Rule(rule.getPriorityLevel(), rule.getName(), rule.getPremisses(), rule.getConclusion());
            rule.getOnEvaluationSucceededCallback().ifPresent(callback -> {
                copy.setOnEvaluationSucceededCallback(callback);
            });
            this.rules.add(copy);
        }
    }

    /**
     * Efface toutes les règles du registre.
     * Après l'appel de cette méthode, le registre sera vide.
     */
    void clear() {
        this.rules.clear();
    }

    /**
     * Ajoute une règle au registre.
     * 
     * @param rule La règle à ajouter.
     */
    void add(Rule rule) {
        this.rules.add(rule);
    }

    /**
     * Supprime une règle du registre.
     * 
     * @param rule La règle à supprimer.
     */
    void remove(Rule rule) {
        this.rules.remove(rule);
    }
}
