package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.util.List;
import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.Fact;

/**
 * La classe {@code FactsRegistry} représente un registre de faits dans un système expert. 
 * Elle permet de gérer une collection de faits, d'ajouter de nouveaux faits, de rechercher un fait par son nom
 * et de récupérer la valeur associée à un fait donné.
 * 
 * Exemple d'utilisation :
 * <pre>
 *   FactsRegistry factsRegistry = new FactsRegistry(new ArrayList&lt;&gt;());
 *   factsRegistry.add(new IntegerFact("Age", 25, 0, null));
 *   Object value = factsRegistry.retrieveFactValueByName("Age");
 * </pre>
 * 
 * @author [Votre nom]
 * @version 1.0
 */
record FactsRegistry(List<Fact<?>> facts) {

    /**
     * Vide le registre des faits.
     * 
     * Cette méthode supprime tous les faits actuellement présents dans le registre.
     */
    void clear() {
        this.facts.clear();
    }

    /**
     * Ajoute un fait au registre.
     * 
     * Cette méthode permet d'ajouter un nouveau fait à la liste des faits du registre.
     * 
     * @param fact Le fait à ajouter.
     * @throws NullPointerException Si le fait fourni est nul.
     */
    void add(Fact<?> fact) {
        this.facts.add(fact);
    }

    /**
     * Recherche un fait par son nom dans le registre.
     * 
     * Cette méthode parcourt tous les faits du registre et renvoie le premier fait
     * qui correspond au nom spécifié. Si aucun fait n'est trouvé, elle renvoie {@code null}.
     * 
     * @param name Le nom du fait à rechercher.
     * @return Le fait trouvé, ou {@code null} si aucun fait n'a été trouvé.
     */
    Fact<?> searchByName(String name) {
        Fact<?> factFound = null;
        for (Fact<?> fact : this.facts) {
            if (fact.getName().equals(name)) {
                factFound = fact;
                break;
            }
        }
        return factFound;
    }

    /**
     * Récupère la valeur d'un fait en fonction de son nom.
     * 
     * Cette méthode utilise la méthode {@link #searchByName(String)} pour rechercher un fait par son nom
     * et retourne la valeur associée à ce fait. Si le fait n'est pas trouvé, elle retourne {@code null}.
     * 
     * @param name Le nom du fait dont on souhaite récupérer la valeur.
     * @return La valeur du fait trouvé, ou {@code null} si le fait n'a pas été trouvé.
     */
    Object retrieveFactValueByName(String name) {
        Object value = null;
        Fact<?> fact = this.searchByName(name);
        if (fact != null) {
            value = fact.getValue();
        }
        return value;
    }
}
