package io.nirahtech.fragments.artificialintelligence.expertsystem.facts;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Question;

/**
 * La classe abstraite {@code TypeFact} sert de base pour la création de faits de différents types
 * dans un système expert. Elle implémente l'interface {@link Fact}, permettant de définir les comportements
 * communs aux différents types de faits.
 * 
 * Un fait est caractérisé par un nom, une valeur, un niveau d'importance et une question associée. Cette classe
 * abstraite définit les méthodes nécessaires pour manipuler ces propriétés, permettant ainsi une gestion flexible
 * des faits dans le système expert.
 * 
 * <p>Les sous-classes de {@code TypeFact} définissent des faits spécifiques en fonction du type de valeur qu'elles
 * contiennent, comme {@link IntegerFact}, {@link FloatFact}, ou {@link StringFact}.</p>
 * 
 * @see Fact
 * @see IntegerFact
 * @see FloatFact
 * @see StringFact
 * 
 * @author VotreNom
 * @version 1.0
 */
public abstract class TypeFact implements Fact {

    
    /**
     * Le nom du fait, par exemple "Température corporelle" ou "Symptômes".
     */
    protected final String name;
    
    /**
     * La valeur du fait, de type générique {@code T}, par exemple 37.5 pour une température ou "Fièvre" pour un symptôme.
     */
    protected final Object value;
    
    /**
     * Le niveau d'importance du fait, utilisé pour prioriser ou filtrer les faits dans le raisonnement.
     */
    protected int level;
    
    /**
     * La question associée au fait, utilisée pour clarifier ou interroger le fait dans un contexte donné.
     */
    protected final Question question;

    /**
     * Constructeur permettant d'initialiser un fait avec un nom, une valeur, un niveau d'importance et une question.
     * 
     * @param name Le nom du fait.
     * @param value La valeur du fait.
     * @param level Le niveau d'importance du fait.
     * @param question La question associée au fait.
     */
    protected TypeFact(String name, Object value, int level, Question question) {
        this.name = name;
        this.value = value;
        this.level = level;
        this.question = question;
    }

    /**
     * Récupère le nom du fait.
     * 
     * @return Le nom du fait.
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Récupère la valeur du fait.
     * 
     * @return La valeur du fait.
     */
    @Override
    public Object getValue() {
        return value;
    }

    /**
     * Récupère le niveau d'importance du fait.
     * 
     * @return Le niveau d'importance du fait.
     */
    @Override
    public int getLevel() {
        return level;
    }

    /**
     * Définit le niveau d'importance du fait.
     * 
     * @param level Le nouveau niveau d'importance à attribuer au fait.
     */
    @Override
    public void setLevel(int level) {
        this.level = level;
    }

    /**
     * Récupère la question associée au fait.
     * 
     * @return La question associée au fait.
     */
    @Override
    public Question getQuestion() {
        return question;
    }

    /**
     * Retourne une représentation sous forme de chaîne de caractères du fait,
     * incluant son nom, sa valeur et son niveau d'importance.
     * 
     * @return La chaîne de caractères représentant le fait.
     */
    @Override
    public String toString() {
        return this.name + "=" + this.value + " (" + this.level + ")";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + ((value == null) ? 0 : value.hashCode());
        result = prime * result + level;
        result = prime * result + ((question == null) ? 0 : question.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        TypeFact other = (TypeFact) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (value == null) {
            if (other.value != null)
                return false;
        } else if (!value.equals(other.value))
            return false;
        if (level != other.level)
            return false;
        if (question == null) {
            if (other.question != null)
                return false;
        } else if (!question.equals(other.question))
            return false;
        return true;
    }

    
}
