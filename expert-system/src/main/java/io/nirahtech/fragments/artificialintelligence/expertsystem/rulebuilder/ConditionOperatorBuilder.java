package io.nirahtech.fragments.artificialintelligence.expertsystem.rulebuilder;

import java.util.List;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Question;

/**
 * Cette classe est responsable de la construction d'opérateurs conditionnels pour une règle dans un système expert.
 * Elle permet de spécifier des conditions sur des variables en utilisant des opérateurs comme égalité, inégalité,
 * comparaison à des valeurs, etc.
 * <p>
 * Les opérateurs définis par cette classe sont utilisés pour construire des expressions conditionnelles qui peuvent
 * ensuite être utilisées dans la construction de règles pour un système expert.
 * </p>
 */
public class ConditionOperatorBuilder {

    /**
     * Le modèle de formatage pour les conditions. Il est utilisé pour créer les chaînes représentant les conditions.
     */
    private static final String CONDITIONAL_PATTERN = "%s%s%s";

    /**
     * Le nom de la variable sur laquelle porte la condition.
     */
    private final String variableName;

    /**
     * La liste des énoncés représentant les conditions de la règle.
     */
    private final List<String> statements;

    /**
     * La question à laquelle cette instance de <code>ConditionOperatorBuilder</code> est associée.
     */
    private final Question question;

    private final ScopedRulesContextBuilder scopedRulesContextBuilder;

    /**
     * Constructeur de la classe <code>ConditionOperatorBuilder</code>.
     * <p>
     * Ce constructeur est utilisé pour initialiser un objet <code>ConditionOperatorBuilder</code> avec une question,
     * une liste d'énoncés et un nom de variable. Il permet ainsi de définir des conditions sur cette variable.
     * </p>
     *
     * @param question La question associée à la condition.
     * @param statements La liste des énoncés où seront ajoutées les conditions.
     * @param variableName Le nom de la variable sur laquelle porte la condition.
     */
    ConditionOperatorBuilder(Question question, final List<String> statements, final String variableName, final ScopedRulesContextBuilder scopedRulesContextBuilder) {
        this.statements = statements;
        this.variableName = variableName;
        this.question = question;
        this.scopedRulesContextBuilder = scopedRulesContextBuilder;
    }

    /**
     * Ajoute une condition de type "égalité" (==) pour la variable.
     * <p>
     * Cette méthode crée une condition qui vérifie si la variable est égale à la valeur donnée.
     * </p>
     *
     * @param value La valeur avec laquelle comparer la variable.
     * @return Un objet <code>StatementBuilder</code> pour ajouter cette condition à la règle.
     */
    public StatementBuilder isEqualsTo(Object value) {
        final String condition = String.format(CONDITIONAL_PATTERN, variableName, "=", String.valueOf(value));
        this.statements.add(condition);
        return new StatementBuilder(this.question, this.statements, this.scopedRulesContextBuilder);
    }

    /**
     * Ajoute une condition de type "inégalité" (!=) pour la variable.
     * <p>
     * Cette méthode crée une condition qui vérifie si la variable est différente de la valeur donnée.
     * </p>
     *
     * @param value La valeur avec laquelle comparer la variable.
     * @return Un objet <code>StatementBuilder</code> pour ajouter cette condition à la règle.
     */
    public StatementBuilder isNot(Object value) {
        final String condition = String.format(CONDITIONAL_PATTERN, variableName, "!=", String.valueOf(value));
        this.statements.add(condition);
        return new StatementBuilder(this.question, this.statements, this.scopedRulesContextBuilder);
    }

    /**
     * Ajoute une condition de type "inférieur à" (&lt;) pour la variable.
     * <p>
     * Cette méthode crée une condition qui vérifie si la variable est inférieure à la valeur donnée.
     * </p>
     *
     * @param value La valeur avec laquelle comparer la variable.
     * @return Un objet <code>StatementBuilder</code> pour ajouter cette condition à la règle.
     */
    public StatementBuilder isLessThan(Object value) {
        final String condition = String.format(CONDITIONAL_PATTERN, variableName, "<", String.valueOf(value));
        this.statements.add(condition);
        return new StatementBuilder(this.question, this.statements, this.scopedRulesContextBuilder);
    }

    /**
     * Ajoute une condition de type "supérieur à" (>) pour la variable.
     * <p>
     * Cette méthode crée une condition qui vérifie si la variable est supérieure à la valeur donnée.
     * </p>
     *
     * @param value La valeur avec laquelle comparer la variable.
     * @return Un objet <code>StatementBuilder</code> pour ajouter cette condition à la règle.
     */
    public StatementBuilder isGreaterThan(Object value) {
        final String condition = String.format(CONDITIONAL_PATTERN, variableName, ">", String.valueOf(value));
        this.statements.add(condition);
        return new StatementBuilder(this.question, this.statements, this.scopedRulesContextBuilder);
    }

    /**
     * Ajoute une condition de type "inférieur ou égal à" (&lt;=) pour la variable.
     * <p>
     * Cette méthode crée une condition qui vérifie si la variable est inférieure ou égale à la valeur donnée.
     * </p>
     *
     * @param value La valeur avec laquelle comparer la variable.
     * @return Un objet <code>StatementBuilder</code> pour ajouter cette condition à la règle.
     */
    public StatementBuilder isLessOrEqualsTo(Object value) {
        final String condition = String.format(CONDITIONAL_PATTERN, variableName, "<=", String.valueOf(value));
        this.statements.add(condition);
        return new StatementBuilder(this.question, this.statements, this.scopedRulesContextBuilder);
    }

    /**
     * Ajoute une condition de type "supérieur ou égal à" (>=) pour la variable.
     * <p>
     * Cette méthode crée une condition qui vérifie si la variable est supérieure ou égale à la valeur donnée.
     * </p>
     *
     * @param value La valeur avec laquelle comparer la variable.
     * @return Un objet <code>StatementBuilder</code> pour ajouter cette condition à la règle.
     */
    public StatementBuilder isGreaterOrEqualsTo(Object value) {
        final String condition = String.format(CONDITIONAL_PATTERN, variableName, ">=", String.valueOf(value));
        this.statements.add(condition);
        return new StatementBuilder(this.question, this.statements, this.scopedRulesContextBuilder);
    }
}
