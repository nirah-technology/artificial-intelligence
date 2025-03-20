package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.util.Objects;

/**
 * Représente une question dans un système expert.
 * Une question est un texte qui peut être utilisé pour obtenir une information
 * ou pour guider un raisonnement dans le système expert.
 * 
 * <p>La classe {@code Question} permet de représenter une question sous forme
 * de chaîne de caractères et offre une méthode statique pour sa création.
 * Exemple d'utilisation :</p>
 * <pre>
 *   Question question = Question.of("Quelle est la température actuelle ?");
 * </pre>
 * 
 * @param text Le texte de la question à poser.
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public record Question(String text) {

    /**
     * Crée une nouvelle instance de {@code Question} à partir d'un texte donné.
     * 
     * @param value Le texte de la question.
     * @return Une nouvelle instance de {@code Question}.
     * @throws NullPointerException si la valeur donnée est {@code null}.
     */
    public static final Question of(final String value) {
        Objects.requireNonNull(value, "La question ne peut pas être nulle");
        return new Question(value);
    }
}
