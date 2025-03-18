package io.nirahtech.fragments.artificialintelligence.expertsystem.facts;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Question;

/**
 * Interface générique représentant un fait dans le système expert.
 * 
 */
public interface Fact {
    
    /**
     * Retourne le nom du fait.
     * @return Le nom du fait.
     */
    String getName();
    
    /**
     * Retourne la valeur associée au fait.
     * @return La valeur du fait.
     */
    Object getValue();
    
    /**
     * Retourne le niveau d'importance du fait.
     * @return Le niveau d'importance.
     */
    int getLevel();
    
    /**
     * Retourne la question associée au fait.
     * @return La question associée.
     */
    Question getQuestion();
    
    /**
     * Modifie le niveau d'importance du fait.
     * @param level Le nouveau niveau d'importance.
     */
    void setLevel(int level);
}