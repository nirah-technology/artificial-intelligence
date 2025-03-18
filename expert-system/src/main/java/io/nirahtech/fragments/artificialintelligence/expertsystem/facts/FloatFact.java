package io.nirahtech.fragments.artificialintelligence.expertsystem.facts;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Question;

/**
 * La classe {@code FloatFact} représente un fait de type {@code Float}, utilisé dans un système expert.
 * Un fait dans ce contexte est une déclaration qui contient une information, ici sous forme d'un nombre à virgule flottante.
 * 
 * Exemple d'utilisation :
 * <pre>
 *     Un fait "Température corporelle" avec une valeur 37.5°C.
 * </pre>
 * 
 * Cette classe hérite de la classe {@link TypeFact}, qui permet de gérer les faits de différents types.
 * Un fait de type flottant est caractérisé par un nom, une valeur, un niveau d'importance et une question associée qui permet
 * d'interroger ou de clarifier le fait dans le contexte d'un raisonnement.
 * 
 * <p>La classe {@code FloatFact} fournit un constructeur permettant de définir ces éléments lors de la création d'un fait.</p>
 * 
 * @see TypeFact
 * @see Fact
 * 
 * @author VotreNom
 * @version 1.0
 */
public final class FloatFact extends TypeFact {

    /**
     * Constructeur permettant de créer un fait de type {@code Float}.
     * Ce constructeur initialise le nom, la valeur, le niveau d'importance et la question associés à ce fait.
     * 
     * @param name Le nom du fait, par exemple "Température corporelle".
     * @param value La valeur du fait, sous forme de {@code Float}, par exemple 37.5.
     * @param level Le niveau d'importance du fait, utilisé pour prioriser ou filtrer les faits.
     * @param question La question associée à ce fait, qui pourrait par exemple être utilisée pour clarifier ou vérifier l'information.
     */
    public FloatFact(String name, Float value, int level, Question question) {
        super(name, value, level, question);
    }
    
}
