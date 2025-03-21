package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.StringJoiner;

import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.Fact;
import io.nirahtech.fragments.artificialintelligence.expertsystem.facts.FactsFactory;
import io.nirahtech.fragments.artificialintelligence.expertsystem.rulebuilder.RuleBuilder;

/**
 * Représente une règle dans un système expert.
 * Une règle se compose de prémisses et d'une conclusion, et peut être utilisée
 * pour déduire de nouveaux faits à partir de faits existants.
 * <p>
 * La structure de la règle suit le format logique :
 * </p>
 * <pre>
 *   IF (prémisses) THEN (conclusion)
 * </pre>
 * La règle est composée de :
 * - Un nom {@code name}, pour identifier la règle.
 * - Une liste de prémisses {@code premisses}, qui sont les faits nécessaires pour appliquer la règle.
 * - Une conclusion {@code conclusion}, qui est le fait déduit lorsque les prémisses sont satisfaites.
 * 
 * Exemple :
 * <pre>
 *   Rule r = new Rule("Exemple de règle", premisses, conclusion);
 * </pre>
 * 
 * La règle peut être convertie en chaîne de caractères et utilisée pour l'analyse de texte sous un format humain.
 * 
 * @author Nicolas METIVIER
 * @version 1.0
 */
public final class Rule {
    private final int priorityLevel;
    private final String name;
    private final List<Fact> premisses;
    private Fact conclusion;
    private Runnable onEvaluationSucceededCallback;

    /**
     * Crée une règle avec un nom, une liste de prémisses et une conclusion.
     * 
     * @param priorityLevel Niveau de priorité de la règle.
     * @param name Le nom de la règle.
     * @param premisses La liste des prémisses de la règle.
     * @param conclusion La conclusion de la règle.
     */
    public Rule(int priorityLevel, final String name, List<Fact> premisses, Fact conclusion) {
        this.priorityLevel = priorityLevel;
        this.name = name;
        this.premisses = premisses;
        this.conclusion = conclusion;
    }



    /**
     * Définit le callback à exécuter lorsque l'évaluation de la règle réussit.
     * 
     * @param onEvaluationSucceededCallback Le callback à exécuter lors d'une évaluation réussie.
     */
    public final void setOnEvaluationSucceededCallback(final Runnable onEvaluationSucceededCallback) {
        this.onEvaluationSucceededCallback = onEvaluationSucceededCallback;
    }

    /**
     * Retourne le callback à exécuter lors d'une évaluation réussie de la règle.
     * 
     * @return Un {@link Optional} contenant le callback s'il est défini, sinon un {@link Optional#empty()}.
     */
    public final Optional<Runnable> getOnEvaluationSucceededCallback() {
        return Optional.ofNullable(this.onEvaluationSucceededCallback);
    }

    /**
     * Retourne le nom de la règle.
     * 
     * @return Le nom de la règle.
     */
    public final String getName() {
        return name;
    }

    /**
     * Retourne le niveau de priorité de la règle.
     * 
     * @return Le niveau de priorité de la règle.
     */
    public int getPriorityLevel() {
        return priorityLevel;
    }

    /**
     * Retourne la liste des prémisses de la règle.
     * 
     * @return La liste des prémisses.
     */
    public final List<Fact> getPremisses() {
        return premisses;
    }

    /**
     * Retourne la conclusion de la règle.
     * 
     * @return La conclusion.
     */
    public final Fact getConclusion() {
        return conclusion;
    }

    /**
     * Modifie la liste des prémisses de la règle.
     * 
     * @param premisses La nouvelle liste des prémisses.
     */
    public final void setPremisses(List<Fact> premisses) {
        this.premisses.clear();
        this.premisses.addAll(premisses);
    }

    /**
     * Modifie la conclusion de la règle.
     * 
     * @param conclusion La nouvelle conclusion.
     */
    public final void setConclusion(Fact conclusion) {
        this.conclusion = conclusion;
    }

    

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + priorityLevel;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + ((premisses == null) ? 0 : premisses.hashCode());
        result = prime * result + ((conclusion == null) ? 0 : conclusion.hashCode());
        result = prime * result
                + ((onEvaluationSucceededCallback == null) ? 0 : onEvaluationSucceededCallback.hashCode());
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
        Rule other = (Rule) obj;
        if (priorityLevel != other.priorityLevel)
            return false;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (premisses == null) {
            if (other.premisses != null)
                return false;
        } else if (!premisses.equals(other.premisses))
            return false;
        if (conclusion == null) {
            if (other.conclusion != null)
                return false;
        } else if (!conclusion.equals(other.conclusion))
            return false;
        if (onEvaluationSucceededCallback == null) {
            if (other.onEvaluationSucceededCallback != null)
                return false;
        } else if (!onEvaluationSucceededCallback.equals(other.onEvaluationSucceededCallback))
            return false;
        return true;
    }



    /**
     * Retourne la représentation sous forme de chaîne de caractères de la règle
     * dans un format lisible pour un humain.
     * 
     * @return La règle sous forme de chaîne de caractères au format :
     *         "nom : IF (premisses) THEN conclusion"
     */
    @Override
    public String toString() {
        String chaine = this.name + " : IF [";

        StringJoiner sj = new StringJoiner(" AND ");
        for (Fact fait : this.premisses) {
            sj.add(fait.toString());
        }

        chaine += sj.toString() + "] THEN " + conclusion.toString();
        return chaine;
    }

    /**
     * Parse une règle au format humain pour en créer une instance de {@code Rule}.
     * Le format attendu pour la règle est :
     * <pre>
     *   nom : IF (prémisses) THEN conclusion
     * </pre>
     * Les prémisses doivent être séparées par "AND".
     * 
     * @param ruleAsHumanFormat La règle sous forme de chaîne de caractères au format humain.
     * @return Une instance de {@code Rule} si le format est valide, {@code null} sinon.
     */
    public static Rule parseRuleAsHumanFormat(String ruleAsHumanFormat) {
        Rule rule = null;
        // Séparation nom:règle
        String[] ruleName = ruleAsHumanFormat.split(":");
        if (ruleName.length == 2) {
            String name = ruleName[0].trim();
            // Séparation premisses THEN conclusion
            String ruleAsString = ruleName[1].trim();
            ruleAsString = ruleAsString.replaceFirst("^" + "IF", "");
            String[] premissesConclusion = ruleAsString.split("THEN");
            if (premissesConclusion.length == 2) {
                // Lecture des premisses
                List<Fact> premisses = new ArrayList<>();
                String[] premissesStr = premissesConclusion[0].split("\\s+(?:AND|OR)\\s+");
                for (String chaine : premissesStr) {
                    String factAsString = chaine.trim();
                    Fact premisse = FactsFactory.createFact(factAsString);
                    premisses.add(premisse);
                }
                // Lecture de la conclusion
                String conclusionStr = premissesConclusion[1].trim();
                Fact conclusion = FactsFactory.createFact(conclusionStr);
                // Création de la règle et ajout à la base
                rule = new Rule(Integer.parseInt(name.replace("R", "")), name, premisses, conclusion);
            }
        }
        return rule;
    }

    /**
     * Crée un nouveau {@link RuleBuilder} pour construire une règle.
     * <p>
     * Cette méthode permet de créer un builder pour assembler une règle en utilisant
     * un processus de construction fluide.
     * </p>
     * 
     * @return Un nouvel objet {@link RuleBuilder}.
     */
    public static RuleBuilder builder() {
        return new RuleBuilder();
    }
}
