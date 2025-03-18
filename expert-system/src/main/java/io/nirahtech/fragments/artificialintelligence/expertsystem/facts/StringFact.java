package io.nirahtech.fragments.artificialintelligence.expertsystem.facts;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Question;

/**
 * La classe {@code StringFact} représente un fait de type {@code String}, utilisé dans un système expert.
 * Un fait dans ce contexte est une déclaration contenant une information sous forme de chaîne de caractères.
 * 
 * Exemple d'utilisation :
 * <pre>
 *     Un diagnostic médical qui demande : "Quels sont vos symptômes ?" avec une réponse libre en texte.
 * </pre>
 * 
 * Cette classe hérite de la classe {@link TypeFact}, qui permet de gérer des faits de différents types.
 * Un fait de type chaîne de caractères est caractérisé par un nom, une valeur sous forme de texte, un niveau d'importance 
 * et une question associée qui permet d'interroger ou de clarifier le fait dans le cadre du raisonnement expert.
 * 
 * <p>La classe {@code StringFact} fournit un constructeur permettant de définir ces éléments lors de la création d'un fait.</p>
 * 
 * @see TypeFact
 * @see Fact
 * 
 * @author VotreNom
 * @version 1.0
 */
public final class StringFact extends TypeFact {

    /**
     * Constructeur permettant de créer un fait de type {@code String}.
     * Ce constructeur initialise le nom, la valeur, le niveau d'importance et la question associés à ce fait.
     * 
     * @param name Le nom du fait, par exemple "Symptômes".
     * @param value La valeur du fait, sous forme de {@code String}, par exemple "Fièvre et toux".
     * @param level Le niveau d'importance du fait, utilisé pour prioriser ou filtrer les faits.
     * @param question La question associée à ce fait, qui pourrait par exemple être utilisée pour clarifier ou vérifier l'information.
     */
    public StringFact(String name, String value, int level, Question question) {
        super(name, value, level, question);
    }
    
}
