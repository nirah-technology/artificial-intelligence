package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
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
public interface ExpertSystemUserInterface {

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


    /**
     * Pose une question à l'utilisateur pour obtenir une valeur entière.
     * 
     * @param question La question à poser à l'utilisateur.
     * @return La valeur entière fournie par l'utilisateur.
     */
    int askIntegerValue(Question question);

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur booléenne.
     * 
     * @param question La question à poser à l'utilisateur.
     * @return La valeur booléenne fournie par l'utilisateur.
     */
    boolean askBooleanValue(Question question);

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur sous forme de chaîne de caractères.
     * 
     * @param question La question à poser à l'utilisateur.
     * @return La chaîne de caractères fournie par l'utilisateur.
     */
    String askStringValue(Question question);

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur flottante.
     * 
     * @param question La question à poser à l'utilisateur.
     * @return La valeur flottante fournie par l'utilisateur.
     */
    float askFloatValue(Question question);

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur de type {@code LocalDateTime}.
     * 
     * @param question La question à poser à l'utilisateur.
     * @return La valeur de type {@code LocalDateTime} fournie par l'utilisateur.
     */
    LocalDateTime askDateTimeValue(Question question);

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur de type {@code LocalDate}.
     * 
     * @param question La question à poser à l'utilisateur.
     * @return La valeur de type {@code LocalDate} fournie par l'utilisateur.
     */
    LocalDate askDateValue(Question question);

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur de type {@code LocalTime}.
     * 
     * @param question La question à poser à l'utilisateur.
     * @return La valeur de type {@code LocalTime} fournie par l'utilisateur.
     */
    LocalTime askTimeValue(Question question);
}
