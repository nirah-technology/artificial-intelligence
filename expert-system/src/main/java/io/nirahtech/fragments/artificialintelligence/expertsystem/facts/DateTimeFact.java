package io.nirahtech.fragments.artificialintelligence.expertsystem.facts;

import java.time.LocalDateTime;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Question;

/**
 * Représente un fait de type date et heure dans le système expert.
 * 
 * <p>Ce type de fait permet d'associer une valeur temporelle à un événement ou une condition,
 * par exemple : "Dernière révision technique de la machine = 2024-03-12".</p>
 */
public final class DateTimeFact extends TypeFact {

    /**
     * Construit un fait temporel avec les informations fournies.
     *
     * @param name Le nom du fait.
     * @param value La date et l'heure associées au fait.
     * @param level Le niveau d'importance du fait.
     * @param question La question associée au fait.
     */
    public DateTimeFact(String name, LocalDateTime value, int level, Question question) {
        super(name, value, level, question);
    }
    
}
