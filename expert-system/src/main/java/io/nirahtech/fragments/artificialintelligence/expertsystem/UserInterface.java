package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.util.List;

import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.Fact;

/**
 * Interface représentant l'interface utilisateur pour un système expert.
 * Cette interface définit les méthodes nécessaires pour interagir avec l'utilisateur
 * dans le cadre d'un système expert. Elle étend l'interface {@link Interrogator}
 * pour inclure les méthodes de collecte des réponses de l'utilisateur,
 * et ajoute des méthodes spécifiques pour afficher les faits et les règles.
 * 
 * Exemple d'utilisation :
 * <pre>
 *   UserInterface ui = new CustomUserInterface();
 *   ui.displayFacts(facts);
 *   ui.displayRules(rules);
 * </pre>
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public interface UserInterface extends Interrogator {

    /**
     * Affiche une liste de faits à l'utilisateur.
     * 
     * @param fact La liste des faits à afficher.
     */
    void displayFacts(List<Fact> fact);

    /**
     * Affiche une liste de règles à l'utilisateur.
     * 
     * @param rules La liste des règles à afficher.
     */
    void displayRules(List<Rule> rules);
}
