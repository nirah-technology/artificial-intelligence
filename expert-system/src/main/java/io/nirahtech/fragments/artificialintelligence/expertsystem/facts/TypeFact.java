package io.nirahtech.fragments.artificialintelligence.expertsystem.facts;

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
 * @param <T> Le type de la valeur associée au fait (ex. {@code Integer}, {@code Float}, {@code String}).
 * 
 * @see Fact
 * @see IntegerFact
 * @see FloatFact
 * @see StringFact
 * 
 * @author VotreNom
 * @version 1.0
 */
abstract class TypeFact<T> implements Fact<T> {
    
    /**
     * Le nom du fait, par exemple "Température corporelle" ou "Symptômes".
     */
    protected final String name;
    
    /**
     * La valeur du fait, de type générique {@code T}, par exemple 37.5 pour une température ou "Fièvre" pour un symptôme.
     */
    protected final T value;
    
    /**
     * Le niveau d'importance du fait, utilisé pour prioriser ou filtrer les faits dans le raisonnement.
     */
    protected int level;
    
    /**
     * La question associée au fait, utilisée pour clarifier ou interroger le fait dans un contexte donné.
     */
    protected final String question;

    /**
     * Constructeur permettant d'initialiser un fait avec un nom, une valeur, un niveau d'importance et une question.
     * 
     * @param name Le nom du fait.
     * @param value La valeur du fait.
     * @param level Le niveau d'importance du fait.
     * @param question La question associée au fait.
     */
    protected TypeFact(String name, T value, int level, String question) {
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
    public T getValue() {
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
    public String getQuestion() {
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
}
