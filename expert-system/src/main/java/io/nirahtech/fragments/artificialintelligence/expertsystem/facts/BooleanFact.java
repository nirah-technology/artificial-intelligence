package io.nirahtech.fragments.artificialintelligence.expertsystem.facts;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Question;

/**
 * Représente un fait de type booléen dans le système expert.
 * 
 * <p>Un fait booléen est une déclaration qui peut être soit vraie soit fausse.
 * Par exemple, "Le moteur fonctionne-t-il ?" peut être un fait booléen avec les valeurs "true" ou "false".</p>
 */
public final class BooleanFact extends TypeFact {

    /**
     * Construit un fait booléen avec les informations fournies.
     *
     * @param name Le nom du fait.
     * @param value La valeur booléenne du fait (true ou false).
     * @param level Le niveau d'importance du fait.
     * @param question La question associée au fait.
     */
    public BooleanFact(String name, Boolean value, int level, Question question) {
        super(name, value, level, question);
    }

    @Override
    public String toString() { 
        String res = ""; 
        if (!(boolean)this.value) { 
            res += "!"; 
        } 
        res += this.name + " (" + this.level + ")"; 
        return res; 
    } 
}
