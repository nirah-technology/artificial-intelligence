package io.nirahtech.fragments.artificialintelligence.expertsystem.facts;


/**
 * Interface générique représentant un fait dans le système expert.
 * 
 * @param <T> Type de la valeur du fait.
 */
public interface Fact<T> {
    
    /**
     * Retourne le nom du fait.
     * @return Le nom du fait.
     */
    String getName();
    
    /**
     * Retourne la valeur associée au fait.
     * @return La valeur du fait.
     */
    T getValue();
    
    /**
     * Retourne le niveau d'importance du fait.
     * @return Le niveau d'importance.
     */
    int getLevel();
    
    /**
     * Retourne la question associée au fait.
     * @return La question associée.
     */
    String getQuestion();
    
    /**
     * Modifie le niveau d'importance du fait.
     * @param level Le nouveau niveau d'importance.
     */
    void setLevel(int level);
}