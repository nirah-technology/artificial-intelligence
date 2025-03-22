package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * L'interface {@code Interrogator} définit les méthodes permettant d'interroger un utilisateur
 * pour obtenir des valeurs de différents types (entier, booléen, chaîne de caractères, flottant, date/heure).
 * Ces méthodes sont utilisées par le moteur d'inférence pour collecter les informations nécessaires
 * à la prise de décision dans un système expert.
 * 
 * Chaque méthode pose une question spécifique à l'utilisateur et attend une réponse du type approprié.
 * Elle est conçue pour être implémentée par des classes qui interagiront avec l'utilisateur, comme des
 * interfaces graphiques ou en ligne de commande.
 * 
 * Exemple d'utilisation :
 * <pre>
 *   Interrogator interrogator = new MyUserInterface();
 *   int age = interrogator.askIntegerValue("Quel est votre âge ?");
 * </pre>
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public interface Interrogator {

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur entière.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param question La question à poser à l'utilisateur.
     * @return La valeur entière fournie par l'utilisateur.
     */
    int askIntegerValue(ExpertSystemUserInterface userInterface, Question question);

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur booléenne.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param question La question à poser à l'utilisateur.
     * @return La valeur booléenne fournie par l'utilisateur.
     */
    boolean askBooleanValue(ExpertSystemUserInterface userInterface, Question question);

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur sous forme de chaîne de caractères.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param question La question à poser à l'utilisateur.
     * @return La chaîne de caractères fournie par l'utilisateur.
     */
    String askStringValue(ExpertSystemUserInterface userInterface, Question question);

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur flottante.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param question La question à poser à l'utilisateur.
     * @return La valeur flottante fournie par l'utilisateur.
     */
    float askFloatValue(ExpertSystemUserInterface userInterface, Question question);

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur de type {@code LocalDateTime}.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param question La question à poser à l'utilisateur.
     * @return La valeur de type {@code LocalDateTime} fournie par l'utilisateur.
     */
    LocalDateTime askDateTimeValue(ExpertSystemUserInterface userInterface, Question question);

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur de type {@code LocalDate}.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param question La question à poser à l'utilisateur.
     * @return La valeur de type {@code LocalDate} fournie par l'utilisateur.
     */
    LocalDate askDateValue(ExpertSystemUserInterface userInterface, Question question);

    /**
     * Pose une question à l'utilisateur pour obtenir une valeur de type {@code LocalTime}.
     * 
     * @param userInterface L'interface utilisateur utilisée pour interagir avec l'utilisateur.
     * @param question La question à poser à l'utilisateur.
     * @return La valeur de type {@code LocalTime} fournie par l'utilisateur.
     */
    LocalTime askTimeValue(ExpertSystemUserInterface userInterface, Question question);
}
