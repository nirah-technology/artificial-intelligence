package io.nirahtech.fragments.artificialintelligence.expertsystem.rulebuilder;

import java.util.List;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Question;

/**
 * Cette classe est utilisée pour construire des déclarations (statements) dans un système expert.
 * Elle permet de formuler des règles en combinant des conditions et des actions à travers des opérateurs logiques
 * (AND, OR), ainsi que des actions à effectuer lorsque certaines conditions sont remplies (THEN).
 * <p>
 * La classe fournit des méthodes pour ajouter des conditions logiques et des actions dans une règle, telles que
 * la combinaison de conditions avec "AND" ou "OR", ainsi que l'activation de variables avec des valeurs spécifiques.
 * </p>
 */
public class StatementBuilder {

    /**
     * La question associée à la règle.
     */
    private final Question question;

    /**
     * La liste des énoncés qui composent la règle.
     */
    private final List<String> statements;

    private final ScopedRulesContextBuilder scopedRulesContextBuilder;

    /**
     * Constructeur de la classe <code>StatementBuilder</code>.
     * <p>
     * Ce constructeur initialise un objet <code>StatementBuilder</code> avec une question et une liste d'énoncés.
     * </p>
     *
     * @param question La question associée à la règle.
     * @param statements La liste des énoncés à construire.
     */
    public StatementBuilder(final Question question, final List<String> statements, final ScopedRulesContextBuilder scopedRulesContextBuilder) {
        this.statements = statements;
        this.question = question;
        this.scopedRulesContextBuilder = scopedRulesContextBuilder;
    }

    /**
     * Ajoute un opérateur logique "AND" à la règle en cours.
     * <p>
     * Cette méthode permet de combiner plusieurs conditions avec un opérateur logique "AND", signifiant que toutes
     * les conditions doivent être remplies pour que la règle soit activée.
     * </p>
     *
     * @return Un objet <code>VariableBuilder</code> pour continuer à ajouter des conditions à la règle.
     */
    public VariableBuilder and() {
        final String and = " AND ";
        this.statements.add(and);
        return new VariableBuilder(this.question, this.statements, this.scopedRulesContextBuilder);
    }

    /**
     * Ajoute un opérateur logique "OR" à la règle en cours.
     * <p>
     * Cette méthode permet de combiner plusieurs conditions avec un opérateur logique "OR", signifiant qu'au moins
     * une des conditions doit être remplie pour que la règle soit activée.
     * </p>
     *
     * @return Un objet <code>VariableBuilder</code> pour continuer à ajouter des conditions à la règle.
     */
    public VariableBuilder or() {
        final String or = " OR ";
        this.statements.add(or);
        return new VariableBuilder(this.question, this.statements, this.scopedRulesContextBuilder);
    }

    /**
     * Ajoute une action à la règle en cas de satisfaction des conditions. 
     * Cette action modifie la valeur d'une variable.
     * <p>
     * Cette méthode ajoute un "THEN" suivi de l'affectation d'une variable avec une valeur donnée, qui sera exécutée
     * lorsque les conditions précédentes sont satisfaites.
     * </p>
     *
     * @param variableName Le nom de la variable à modifier.
     * @param variableValue La valeur à attribuer à la variable.
     * @return Un objet <code>Builder</code> pour continuer à ajouter des éléments à la règle.
     */
    public Builder then(String variableName, Object variableValue) {
        String questionAsString = String.format("(%s)", this.question.text());
        this.statements.add(questionAsString);
        String then = String.format(") THEN %s=%s", variableName, String.valueOf(variableValue));
        this.statements.add(then);
        final Builder builder = new Builder(this.statements, this.scopedRulesContextBuilder);
        return builder;
    }

    /**
     * Ajoute une action à la règle en cas de satisfaction des conditions.
     * Cette action consiste à définir une variable booléenne sur true.
     * <p>
     * Cette méthode ajoute un "THEN" suivi de l'activation d'une variable booléenne spécifiée.
     * </p>
     *
     * @param booleanVariableNameToSetToTrue Le nom de la variable booléenne à activer.
     * @return Un objet <code>Builder</code> pour continuer à ajouter des éléments à la règle.
     */
    public Builder then(String booleanVariableNameToSetToTrue) {
        String questionAsString = String.format("(%s)", this.question.text());
        this.statements.add(questionAsString);
        String then = String.format(") THEN %s", booleanVariableNameToSetToTrue);
        this.statements.add(then);
        final Builder builder = new Builder(this.statements, this.scopedRulesContextBuilder);
        return builder;
    }

    
}
